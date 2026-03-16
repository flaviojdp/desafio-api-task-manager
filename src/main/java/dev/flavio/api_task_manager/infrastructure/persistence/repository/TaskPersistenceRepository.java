package dev.flavio.api_task_manager.infrastructure.persistence.repository;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import dev.flavio.api_task_manager.infrastructure.persistence.datasource.TaskDataSource;
import dev.flavio.api_task_manager.infrastructure.persistence.mapper.TaskPersistenceMapper;
import dev.flavio.api_task_manager.infrastructure.persistence.mapper.UserPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TaskPersistenceRepository implements TaskRepository {

    private final TaskDataSource dataSource;
    private final TaskPersistenceMapper mapper;
    private final UserPersistenceMapper userMapper;

    @Override
    public Task create(Task task) {
        return mapper.toDomain(dataSource.save(mapper.toEntity(task)));
    }

    @Override
    public Task update(Task task) {
        return mapper.toDomain(dataSource.save(mapper.toEntity(task)));
    }

    @Override
    public void delete(Long id) {
        dataSource.deleteById(id);
    }

    @Override
    public Optional<Task> findById(Long id) {
        return dataSource.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Task> findAllByProject(Long projectId) {
        return dataSource.findAllByProjectId(projectId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public int countByAssigneeAndStatus(User assignee, TaskStatus status) {
        return dataSource.countByAssigneeAndStatus(userMapper.toEntity(assignee), status);
    }
}