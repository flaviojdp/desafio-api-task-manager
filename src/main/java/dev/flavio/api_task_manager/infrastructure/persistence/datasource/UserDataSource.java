package dev.flavio.api_task_manager.infrastructure.persistence.datasource;

import dev.flavio.api_task_manager.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserDataSource extends JpaRepository<UserEntity, UUID> {
}
