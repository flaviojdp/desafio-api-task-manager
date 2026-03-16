package dev.flavio.api_task_manager.domain.model;

import java.util.Map;

public record TaskReport(
    Map<TaskStatus, Long> byStatus,
    Map<TaskPriority, Long> byPriority
) {}