package dev.flavio.api_task_manager.domain.repository;

import dev.flavio.api_task_manager.domain.model.Project;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectRepository {
    Project create(Project project);
    Project update(Project project);
    void delete(UUID id);
    Optional<Project> findById(UUID id);
    List<Project> findAll();
}