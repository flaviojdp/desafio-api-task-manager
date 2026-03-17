package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeleteTaskUseCaseTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private DeleteTaskUseCase useCase;

    @Test
    void shouldDeleteTaskSuccessfully() {
        var taskId = 1L;
        var task = new Task(taskId, "Test", "Desc", null, null, null, null, null, null, null);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        useCase.execute(taskId);

        verify(taskRepository).delete(taskId);
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        var taskId = 1L;

        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(taskId));
    }
}