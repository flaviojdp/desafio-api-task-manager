package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.*;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest {

    @Mock
    private TaskRepository taskRepository;
    @Mock
    private ProjectRepository projectRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CreateTaskUseCase useCase;

    @Test
    void shouldCreateTaskSuccessfully() {
        var projectId = 1L;
        var assigneeId = UUID.randomUUID();
        var assignee = new User(assigneeId, "Assignee", null, null, null);
        var project = new Project(projectId, "Project", "Desc", null, List.of(assignee));
        var input = new CreateTaskUseCase.Input("Title", "Desc", TaskStatus.TODO, TaskPriority.MEDIUM, LocalDateTime.now(), projectId, assigneeId);

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));
        when(userRepository.findById(assigneeId)).thenReturn(Optional.of(assignee));

        useCase.execute(input);

        verify(taskRepository).create(any(Task.class));
    }

    @Test
    void shouldThrowExceptionWhenAssigneeIsNotMember() {
        var projectId = 1L;
        var assigneeId = UUID.randomUUID();
        var assignee = new User(assigneeId, "Assignee", null, null, null);
        var owner = new User(UUID.randomUUID(), "Owner", null, null, null);
        var project = new Project(projectId, "Project", "Desc", owner, Collections.emptyList());
        var input = new CreateTaskUseCase.Input("Title", "Desc", TaskStatus.TODO, TaskPriority.MEDIUM, LocalDateTime.now(), projectId, assigneeId);

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));
        when(userRepository.findById(assigneeId)).thenReturn(Optional.of(assignee));

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));
    }

    @Test
    void shouldThrowExceptionWhenWipLimitReached() {
        var projectId = 1L;
        var assigneeId = UUID.randomUUID();
        var assignee = new User(assigneeId, "Assignee", null, null, null);
        var project = new Project(projectId, "Project", "Desc", null, List.of(assignee));
        var input = new CreateTaskUseCase.Input("Title", "Desc", TaskStatus.IN_PROGRESS, TaskPriority.MEDIUM, LocalDateTime.now(), projectId, assigneeId);

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));
        when(userRepository.findById(assigneeId)).thenReturn(Optional.of(assignee));
        when(taskRepository.countByAssigneeAndStatus(assignee, TaskStatus.IN_PROGRESS)).thenReturn(5);

        assertThrows(IllegalStateException.class, () -> useCase.execute(input));
    }
}