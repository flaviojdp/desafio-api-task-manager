package dev.flavio.api_task_manager.domain.model;

import java.util.List;

public record Project(
    Long id,
    String name,
    String description,
    User owner,
    List<User> members
) {}