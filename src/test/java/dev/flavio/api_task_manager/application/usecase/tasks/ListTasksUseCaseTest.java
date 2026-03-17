package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListTasksUseCaseTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private ListTasksUseCase useCase;

    @Test
    void shouldReturnListOfTasks() {
        var projectId = 1L;
        var task1 = new Task(1L, "Task 1", "Desc 1", null, null, null, null, null, null, null);
        var task2 = new Task(2L, "Task 2", "Desc 2", null, null, null, null, null, null, null);
        var tasks = List.of(task1, task2);

        when(taskRepository.findAndSort(eq(projectId), any(), any(), any(), any(), any(), any(Sort.class))).thenReturn(tasks);

        var result = useCase.execute(projectId, null, null, null, null, null, null, null);

        assertEquals(2, result.size());
        assertEquals(tasks, result);
    }
}