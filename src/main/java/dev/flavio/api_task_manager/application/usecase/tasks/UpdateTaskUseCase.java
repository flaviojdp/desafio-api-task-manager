package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.model.TaskPriority;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateTaskUseCase {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    public Task execute(Long taskId, Input input) {
        Task existingTask = taskRepository.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        if (existingTask.status() == TaskStatus.DONE && input.status() == TaskStatus.TODO) {
            throw new IllegalArgumentException("Cannot change status from DONE to TODO");
        }

        if (existingTask.priority() == TaskPriority.CRITICAL && input.status() == TaskStatus.DONE) {
            User user = userRepository.findById(input.userId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
            if (!user.equals(existingTask.project().owner())) {
                throw new IllegalArgumentException("Only the project owner can close CRITICAL tasks");
            }
        }

        User assignee = existingTask.assignee();
        if (input.assigneeId() != null && !input.assigneeId().equals(assignee.id())) {
            assignee = userRepository.findById(input.assigneeId())
                    .orElseThrow(() -> new IllegalArgumentException("Assignee not found"));
            if (!existingTask.project().members().contains(assignee) && !existingTask.project().owner().equals(assignee)) {
                throw new IllegalArgumentException("Assignee must be a member or the owner of the project");
            }
        }

        if (input.status() == TaskStatus.IN_PROGRESS && existingTask.status() != TaskStatus.IN_PROGRESS) {
            if (taskRepository.countByAssigneeAndStatus(assignee, TaskStatus.IN_PROGRESS) >= 5) {
                throw new IllegalStateException("Assignee has reached the WIP limit of 5 tasks in progress");
            }
        }

        Task updatedTask = new Task(
                existingTask.id(),
                input.title() != null ? input.title() : existingTask.title(),
                input.description() != null ? input.description() : existingTask.description(),
                input.status() != null ? input.status() : existingTask.status(),
                input.priority() != null ? input.priority() : existingTask.priority(),
                existingTask.createdAt(),
                LocalDateTime.now(),
                input.deadline() != null ? input.deadline() : existingTask.deadline(),
                existingTask.project(),
                assignee
        );

        return taskRepository.update(updatedTask);
    }

    public record Input(
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority,
            LocalDateTime deadline,
            UUID assigneeId,
            UUID userId // User performing the action
    ) {}
}