package dev.flavio.api_task_manager.domain.model;

import java.util.List;
import java.util.UUID;

public record Project(
    UUID id,
    String name,
    String description,
    User owner,
    List<User> members
) {}