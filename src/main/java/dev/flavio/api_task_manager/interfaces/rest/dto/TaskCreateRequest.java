package dev.flavio.api_task_manager.interfaces.rest.dto;

import dev.flavio.api_task_manager.domain.model.TaskPriority;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

public record TaskCreateRequest(
    @NotBlank String title,
    String description,
    TaskStatus status,
    @NotNull TaskPriority priority,
    LocalDateTime deadline,
    @NotNull Long projectId,
    @NotNull UUID assigneeId
) {}