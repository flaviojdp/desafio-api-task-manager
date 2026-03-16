package dev.flavio.api_task_manager.interfaces.rest.dto;

import java.util.List;
import java.util.UUID;

public record ProjectResponse(
    Long id,
    String name,
    String description,
    UUID ownerId,
    List<UUID> memberIds
) {}