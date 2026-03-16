package dev.flavio.api_task_manager.infrastructure.persistence.datasource;

import dev.flavio.api_task_manager.infrastructure.persistence.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectDataSource extends JpaRepository<ProjectEntity, Long> {
}