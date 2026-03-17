package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchTasksUseCaseTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private SearchTasksUseCase useCase;

    @Test
    void shouldReturnListOfTasksWhenSearchTextMatches() {
        var text = "Test";
        var task1 = new Task(1L, "Test Task", "Desc", null, null, null, null, null, null, null);
        var tasks = List.of(task1);

        when(taskRepository.search(text)).thenReturn(tasks);

        var result = useCase.execute(text);

        assertEquals(1, result.size());
        assertEquals(tasks, result);
    }
}