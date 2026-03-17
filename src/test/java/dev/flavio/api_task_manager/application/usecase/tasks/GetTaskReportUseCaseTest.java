package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.TaskPriority;
import dev.flavio.api_task_manager.domain.model.TaskReport;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetTaskReportUseCaseTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private GetTaskReportUseCase useCase;

    @Test
    void shouldReturnTaskReport() {
        var projectId = 1L;
        var byStatus = Map.of(TaskStatus.TODO, 10L);
        var byPriority = Map.of(TaskPriority.HIGH, 5L);
        var report = new TaskReport(byStatus, byPriority);

        when(taskRepository.getReport(projectId)).thenReturn(report);

        var result = useCase.execute(projectId);

        assertEquals(report, result);
    }
}