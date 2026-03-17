package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.*;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateTaskUseCaseTest {

    @Mock
    private TaskRepository taskRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UpdateTaskUseCase useCase;

    @Test
    void shouldUpdateTaskSuccessfully() {
        var taskId = 1L;
        var existingTask = new Task(taskId, "Title", "Desc", TaskStatus.TODO, TaskPriority.MEDIUM, null, null, null, null, null);
        var input = new UpdateTaskUseCase.Input(null, null, TaskStatus.IN_PROGRESS, null, null, null, null);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));

        useCase.execute(taskId, input);

        verify(taskRepository).update(any(Task.class));
    }

    @Test
    void shouldThrowExceptionWhenTransitioningFromDoneToTodo() {
        var taskId = 1L;
        var existingTask = new Task(taskId, "Title", "Desc", TaskStatus.DONE, TaskPriority.MEDIUM, null, null, null, null, null);
        var input = new UpdateTaskUseCase.Input(null, null, TaskStatus.TODO, null, null, null, null);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(taskId, input));
    }

    @Test
    void shouldThrowExceptionWhenClosingCriticalTaskAsNonOwner() {
        var taskId = 1L;
        var owner = new User(UUID.randomUUID(), "Owner", null, null, null);
        var nonOwner = new User(UUID.randomUUID(), "Non-Owner", null, null, null);
        var project = new Project(1L, "Project", "Desc", owner, null);
        var existingTask = new Task(taskId, "Title", "Desc", TaskStatus.IN_PROGRESS, TaskPriority.CRITICAL, null, null, null, project, null);
        var input = new UpdateTaskUseCase.Input(null, null, TaskStatus.DONE, null, null, null, nonOwner.id());

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));
        when(userRepository.findById(nonOwner.id())).thenReturn(Optional.of(nonOwner));

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(taskId, input));
    }
}