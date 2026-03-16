package dev.flavio.api_task_manager.application.usecase.projects;

import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteProjectUseCase {

    private final ProjectRepository projectRepository;

    public void execute(UUID id) {
        if (projectRepository.findById(id).isEmpty()) {
            throw new IllegalArgumentException("Project not found");
        }
        projectRepository.delete(id);
    }
}