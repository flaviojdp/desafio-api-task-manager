package dev.flavio.api_task_manager.domain.repository;

import dev.flavio.api_task_manager.domain.model.Project;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository {
    Project create(Project project);
    Project update(Project project);
    void delete(Long id);
    Optional<Project> findById(Long id);
    List<Project> findAll();
}