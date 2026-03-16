package dev.flavio.api_task_manager.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Task(
    Long id,
    String title,
    String description,
    TaskStatus status,
    TaskPriority priority,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    LocalDateTime deadline,
    Project project,
    User assignee
) {}