package dev.flavio.api_task_manager.domain.repository;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.model.TaskPriority;
import dev.flavio.api_task_manager.domain.model.TaskReport;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.domain.model.User;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository {
    Task create(Task task);
    Task update(Task task);
    void delete(Long id);
    Optional<Task> findById(Long id);
    List<Task> findAllByProject(Long projectId);
    int countByAssigneeAndStatus(User assignee, TaskStatus status);
    List<Task> search(String text);
    List<Task> findAndSort(Long projectId, TaskStatus status, TaskPriority priority, UUID assigneeId, LocalDateTime startDate, LocalDateTime endDate, Sort sort);
    TaskReport getReport(Long projectId);
}