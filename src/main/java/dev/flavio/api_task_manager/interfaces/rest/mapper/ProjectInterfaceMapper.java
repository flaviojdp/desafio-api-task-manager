package dev.flavio.api_task_manager.interfaces.rest.mapper;

import dev.flavio.api_task_manager.application.usecase.projects.CreateProjectUseCase;
import dev.flavio.api_task_manager.application.usecase.projects.UpdateProjectUseCase;
import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectCreateRequest;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectResponse;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectUpdateRequest;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ProjectInterfaceMapper {

    public CreateProjectUseCase.Input toInput(ProjectCreateRequest request) {
        return new CreateProjectUseCase.Input(
                request.name(),
                request.description(),
                request.ownerId(),
                request.memberIds()
        );
    }

    public UpdateProjectUseCase.Input toInput(ProjectUpdateRequest request) {
        return new UpdateProjectUseCase.Input(
                request.name(),
                request.description(),
                request.ownerId(),
                request.memberIds()
        );
    }

    public ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.id(),
                project.name(),
                project.description(),
                project.owner().id(),
                project.members().stream().map(m -> m.id()).collect(Collectors.toList())
        );
    }
}