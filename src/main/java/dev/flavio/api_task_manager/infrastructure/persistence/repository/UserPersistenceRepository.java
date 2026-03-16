package dev.flavio.api_task_manager.infrastructure.persistence.repository;

import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import dev.flavio.api_task_manager.infrastructure.persistence.datasource.UserDataSource;
import dev.flavio.api_task_manager.infrastructure.persistence.mapper.UserPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserPersistenceRepository implements UserRepository {
    private final UserDataSource dataSource;
    private final UserPersistenceMapper mapper;

    @Override
    public void create(User user) {
        var entity = mapper.toEntity(user);
        dataSource.save(entity);
    }
}
