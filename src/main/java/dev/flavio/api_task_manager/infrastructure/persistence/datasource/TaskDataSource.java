package dev.flavio.api_task_manager.infrastructure.persistence.datasource;

import dev.flavio.api_task_manager.infrastructure.persistence.entity.TaskEntity;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaskDataSource extends JpaRepository<TaskEntity, Long> {
    List<TaskEntity> findAllByProjectId(Long projectId);
    int countByAssigneeAndStatus(UserEntity assignee, TaskStatus status);
}