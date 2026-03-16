package dev.flavio.api_task_manager.domain.repository;

import dev.flavio.api_task_manager.domain.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    User create(User user);
    Optional<User> findById(UUID id);
    List<User> findAllById(List<UUID> ids);
}