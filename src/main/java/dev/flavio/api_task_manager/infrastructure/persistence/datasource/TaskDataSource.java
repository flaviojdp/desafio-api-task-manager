package dev.flavio.api_task_manager.infrastructure.persistence.datasource;

import dev.flavio.api_task_manager.infrastructure.persistence.entity.TaskEntity;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskDataSource extends JpaRepository<TaskEntity, Long>, JpaSpecificationExecutor<TaskEntity> {
    List<TaskEntity> findAllByProjectId(Long projectId);
    int countByAssigneeAndStatus(UserEntity assignee, TaskStatus status);

    @Query("SELECT t FROM TaskEntity t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :text, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :text, '%'))")
    List<TaskEntity> searchByText(@Param("text") String text);

    @Query("SELECT t.status, COUNT(t) FROM TaskEntity t WHERE t.project.id = :projectId GROUP BY t.status")
    List<Object[]> countTasksByStatus(@Param("projectId") Long projectId);

    @Query("SELECT t.priority, COUNT(t) FROM TaskEntity t WHERE t.project.id = :projectId GROUP BY t.priority")
    List<Object[]> countTasksByPriority(@Param("projectId") Long projectId);
}