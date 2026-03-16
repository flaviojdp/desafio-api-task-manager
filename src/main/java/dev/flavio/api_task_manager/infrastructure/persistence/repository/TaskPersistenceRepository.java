package dev.flavio.api_task_manager.infrastructure.persistence.repository;

import dev.flavio.api_task_manager.domain.model.*;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import dev.flavio.api_task_manager.infrastructure.persistence.datasource.TaskDataSource;
import dev.flavio.api_task_manager.infrastructure.persistence.entity.TaskEntity;
import dev.flavio.api_task_manager.infrastructure.persistence.mapper.TaskPersistenceMapper;
import dev.flavio.api_task_manager.infrastructure.persistence.mapper.UserPersistenceMapper;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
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

    @Override
    public List<Task> search(String text) {
        return dataSource.searchByText(text).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Task> findAndSort(Long projectId, TaskStatus status, TaskPriority priority, UUID assigneeId, LocalDateTime startDate, LocalDateTime endDate, Sort sort) {
        Specification<TaskEntity> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("project").get("id"), projectId));
            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            if (priority != null) {
                predicates.add(cb.equal(root.get("priority"), priority));
            }
            if (assigneeId != null) {
                predicates.add(cb.equal(root.get("assignee").get("id"), assigneeId));
            }
            if (startDate != null && endDate != null) {
                predicates.add(cb.between(root.get("createdAt"), startDate, endDate));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return dataSource.findAll(spec, sort).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public TaskReport getReport(Long projectId) {
        Map<TaskStatus, Long> byStatus = dataSource.countTasksByStatus(projectId).stream()
                .collect(Collectors.toMap(row -> (TaskStatus) row[0], row -> (Long) row[1]));

        Map<TaskPriority, Long> byPriority = dataSource.countTasksByPriority(projectId).stream()
                .collect(Collectors.toMap(row -> (TaskPriority) row[0], row -> (Long) row[1]));

        return new TaskReport(byStatus, byPriority);
    }
}