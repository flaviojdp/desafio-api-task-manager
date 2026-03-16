package dev.flavio.api_task_manager.domain.repository;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task create(Task task);
    Task update(Task task);
    void delete(Long id);
    Optional<Task> findById(Long id);
    List<Task> findAllByProject(Long projectId);
    int countByAssigneeAndStatus(User assignee, TaskStatus status);
}