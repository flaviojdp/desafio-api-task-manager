package dev.flavio.api_task_manager.interfaces.rest.dto;

import dev.flavio.api_task_manager.domain.model.TaskPriority;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record TaskUpdateRequest(
    String title,
    String description,
    TaskStatus status,
    TaskPriority priority,
    LocalDateTime deadline,
    UUID assigneeId,
    UUID userId // Quem está atualizando, para regra CRITICAL
) {}