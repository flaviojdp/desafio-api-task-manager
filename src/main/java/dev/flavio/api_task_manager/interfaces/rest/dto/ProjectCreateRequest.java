package dev.flavio.api_task_manager.interfaces.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

public record ProjectCreateRequest(
    @NotBlank String name,
    @NotBlank String description,
    @NotNull UUID ownerId,
    @NotEmpty
    List<UUID> memberIds
) {}