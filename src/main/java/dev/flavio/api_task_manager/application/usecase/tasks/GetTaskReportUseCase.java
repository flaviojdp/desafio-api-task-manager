package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.TaskReport;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetTaskReportUseCase {

    private final TaskRepository taskRepository;

    public TaskReport execute(Long projectId) {
        return taskRepository.getReport(projectId);
    }
}