package dev.flavio.api_task_manager.application.usecase.projects;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListProjectsUseCase {

    private final ProjectRepository projectRepository;

    public List<Project> execute() {
        return projectRepository.findAll();
    }
}