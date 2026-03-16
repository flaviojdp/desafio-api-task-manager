package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.model.TaskPriority;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ListTasksUseCase {

    private final TaskRepository taskRepository;

    public List<Task> execute(Long projectId, TaskStatus status, TaskPriority priority, UUID assigneeId, LocalDateTime startDate, LocalDateTime endDate, String sortBy, String sortDirection) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection != null ? sortDirection : "ASC"), sortBy != null ? sortBy : "createdAt");
        return taskRepository.findAndSort(projectId, status, priority, assigneeId, startDate, endDate, sort);
    }
}