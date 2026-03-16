package dev.flavio.api_task_manager.domain.model;

import dev.flavio.api_task_manager.domain.objectvalue.Email;

import java.util.UUID;

public record User(UUID id, String name, Email email, String password, Role role) {
}
