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
public class CreateProjectUseCase {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public Project execute(Input input) {
        User owner = userRepository.findById(input.ownerId())
                .orElseThrow(() -> new IllegalArgumentException("Owner not found"));

        List<User> members = userRepository.findAllById(input.memberIds());

        if (members.size() != input.memberIds().size()) {
            throw new IllegalArgumentException("Some members were not found");
        }

        return projectRepository.create(
                new Project(
                        null,
                        input.name(),
                        input.description(),
                        owner,
                        members
                )
        );
    }

    public record Input(String name, String description, UUID ownerId, List<UUID> memberIds) {}
}