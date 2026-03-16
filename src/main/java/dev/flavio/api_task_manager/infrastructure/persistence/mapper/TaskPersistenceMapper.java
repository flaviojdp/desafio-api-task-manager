package dev.flavio.api_task_manager.infrastructure.persistence.mapper;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.infrastructure.persistence.entity.TaskEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskPersistenceMapper {

    private final ProjectPersistenceMapper projectMapper;
    private final UserPersistenceMapper userMapper;

    public TaskEntity toEntity(Task task) {
        TaskEntity entity = new TaskEntity();
        entity.setId(task.id());
        entity.setTitle(task.title());
        entity.setDescription(task.description());
        entity.setStatus(task.status());
        entity.setPriority(task.priority());
        entity.setCreatedAt(task.createdAt());
        entity.setUpdatedAt(task.updatedAt());
        entity.setDeadline(task.deadline());
        if (task.project() != null) {
            entity.setProject(projectMapper.toEntity(task.project()));
        }
        if (task.assignee() != null) {
            entity.setAssignee(userMapper.toEntity(task.assignee()));
        }
        return entity;
    }

    public Task toDomain(TaskEntity entity) {
        return new Task(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getPriority(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.getDeadline(),
                entity.getProject() != null ? projectMapper.toDomain(entity.getProject()) : null,
                entity.getAssignee() != null ? userMapper.toDomain(entity.getAssignee()) : null
        );
    }
}