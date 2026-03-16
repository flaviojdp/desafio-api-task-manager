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
public class CreateTaskUseCase {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public Task execute(Input input) {
        Project project = projectRepository.findById(input.projectId())
                .orElseThrow(() -> new IllegalArgumentException("Project not found"));

        User assignee = userRepository.findById(input.assigneeId())
                .orElseThrow(() -> new IllegalArgumentException("Assignee not found"));

        if (!project.members().contains(assignee) && !project.owner().equals(assignee)) {
            throw new IllegalArgumentException("Assignee must be a member or the owner of the project");
        }

        if (input.status() == TaskStatus.IN_PROGRESS && taskRepository.countByAssigneeAndStatus(assignee, TaskStatus.IN_PROGRESS) >= 5) {
            throw new IllegalStateException("Assignee has reached the WIP limit of 5 tasks in progress");
        }

        Task task = new Task(
                null,
                input.title(),
                input.description(),
                input.status(),
                input.priority(),
                LocalDateTime.now(),
                LocalDateTime.now(),
                input.deadline(),
                project,
                assignee
        );

        return taskRepository.create(task);
    }

    public record Input(
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority,
            LocalDateTime deadline,
            Long projectId,
            UUID assigneeId
    ) {}
}