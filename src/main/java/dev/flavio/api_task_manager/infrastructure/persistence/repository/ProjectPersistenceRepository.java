package dev.flavio.api_task_manager.infrastructure.persistence.repository;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import dev.flavio.api_task_manager.infrastructure.persistence.datasource.ProjectDataSource;
import dev.flavio.api_task_manager.infrastructure.persistence.entity.ProjectEntity;
import dev.flavio.api_task_manager.infrastructure.persistence.mapper.ProjectPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProjectPersistenceRepository implements ProjectRepository {
    private final ProjectDataSource dataSource;
    private final ProjectPersistenceMapper mapper;

    @Override
    public Project create(Project project) {
        ProjectEntity entity = mapper.toEntity(project);
        entity = dataSource.save(entity);
        return mapper.toDomain(entity);
    }

    @Override
    public Project update(Project project) {
        ProjectEntity entity = mapper.toEntity(project);
        entity = dataSource.save(entity);
        return mapper.toDomain(entity);
    }

    @Override
    public void delete(Long id) {
        dataSource.deleteById(id);
    }

    @Override
    public Optional<Project> findById(Long id) {
        return dataSource.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Project> findAll() {
        return dataSource.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}