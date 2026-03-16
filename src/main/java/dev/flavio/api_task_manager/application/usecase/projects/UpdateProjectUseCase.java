package dev.flavio.api_task_manager.application.usecase.projects;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateProjectUseCase {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public Project execute(UUID id, Input input) {
        Project existingProject = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Project not found"));

        User owner = existingProject.owner();
        if (input.ownerId() != null && !input.ownerId().equals(owner.id())) {
            owner = userRepository.findById(input.ownerId())
                    .orElseThrow(() -> new IllegalArgumentException("Owner not found"));
        }

        List<User> members = existingProject.members();
        if (input.memberIds() != null) {
            members = userRepository.findAllById(input.memberIds());
            if (members.size() != input.memberIds().size()) {
                throw new IllegalArgumentException("Some members were not found");
            }
        }

        return projectRepository.update(
                new Project(
                        existingProject.id(),
                        input.name() != null ? input.name() : existingProject.name(),
                        input.description() != null ? input.description() : existingProject.description(),
                        owner,
                        members
                )
        );
    }

    public record Input(String name, String description, UUID ownerId, List<UUID> memberIds) {}
}