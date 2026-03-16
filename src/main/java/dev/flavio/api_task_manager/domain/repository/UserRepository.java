package dev.flavio.api_task_manager.domain.repository;

import dev.flavio.api_task_manager.domain.model.User;

public interface UserRepository {

    void create(User user);
}
