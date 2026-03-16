package dev.flavio.api_task_manager.infrastructure.persistence.mapper;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.infrastructure.persistence.entity.ProjectEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProjectPersistenceMapper {

    private final UserPersistenceMapper userMapper;

    public ProjectEntity toEntity(Project project) {
        ProjectEntity entity = new ProjectEntity();
        entity.setId(project.id());
        entity.setName(project.name());
        entity.setDescription(project.description());
        
        if (project.owner() != null) {
            entity.setOwner(userMapper.toEntity(project.owner()));
        }
        
        if (project.members() != null) {
            entity.setMembers(project.members().stream()
                    .map(userMapper::toEntity)
                    .collect(Collectors.toList()));
        } else {
             entity.setMembers(Collections.emptyList());
        }
        return entity;
    }

    public Project toDomain(ProjectEntity entity) {
        return new Project(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getOwner() != null ? userMapper.toDomain(entity.getOwner()) : null,
                entity.getMembers() != null ? entity.getMembers().stream()
                        .map(userMapper::toDomain)
                        .collect(Collectors.toList()) : Collections.emptyList()
        );
    }
}