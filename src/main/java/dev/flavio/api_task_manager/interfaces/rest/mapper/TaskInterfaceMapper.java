package dev.flavio.api_task_manager.interfaces.rest.mapper;

import dev.flavio.api_task_manager.application.usecase.tasks.CreateTaskUseCase;
import dev.flavio.api_task_manager.application.usecase.tasks.UpdateTaskUseCase;
import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import dev.flavio.api_task_manager.interfaces.rest.dto.TaskCreateRequest;
import dev.flavio.api_task_manager.interfaces.rest.dto.TaskResponse;
import dev.flavio.api_task_manager.interfaces.rest.dto.TaskUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskInterfaceMapper {

    private final UserRepository userRepository;

    public CreateTaskUseCase.Input toInput(TaskCreateRequest request) {
        return new CreateTaskUseCase.Input(
                request.title(),
                request.description(),
                request.status(),
                request.priority(),
                request.deadline(),
                request.projectId(),
                request.assigneeId()
        );
    }

    public UpdateTaskUseCase.Input toInput(TaskUpdateRequest request) {
        return new UpdateTaskUseCase.Input(
                request.title(),
                request.description(),
                request.status(),
                request.priority(),
                request.deadline(),
                request.assigneeId(),
                request.userId()
        );
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.id(),
                task.title(),
                task.description(),
                task.status(),
                task.priority(),
                task.createdAt(),
                task.updatedAt(),
                task.deadline(),
                task.project().id(),
                task.assignee().id()
        );
    }
}