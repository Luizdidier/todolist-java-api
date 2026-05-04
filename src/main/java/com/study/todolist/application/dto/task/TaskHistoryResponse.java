package com.study.todolist.application.dto.task;

import java.time.Instant;
import java.util.UUID;

import com.study.todolist.domain.enums.TaskStatus;

public record TaskHistoryResponse(
    UUID id,
    TaskStatus fromStatus,
    TaskStatus toStatus,
    UUID changedByUserId,
    Instant changedAt,
    String note
) {
}
