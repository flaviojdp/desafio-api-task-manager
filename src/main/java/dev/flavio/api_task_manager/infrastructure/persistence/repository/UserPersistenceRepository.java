package dev.flavio.api_task_manager.infrastructure.persistence.repository;

import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import dev.flavio.api_task_manager.infrastructure.persistence.datasource.UserDataSource;
import dev.flavio.api_task_manager.infrastructure.persistence.mapper.UserPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserPersistenceRepository implements UserRepository {
    private final UserDataSource dataSource;
    private final UserPersistenceMapper mapper;

    @Override
    public User create(User user) {
        var entity = mapper.toEntity(user);
        return mapper.toDomain(dataSource.save(entity));
    }

    @Override
    public Optional<User> findById(UUID id) {
        return dataSource.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<User> findAllById(List<UUID> ids) {
        return dataSource.findAll().stream().map(mapper::toDomain).toList();
    }
}
