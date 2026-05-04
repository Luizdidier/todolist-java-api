package com.study.todolist.application.dto.task;

import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.study.todolist.domain.enums.TaskStatus;

public record TaskResponse(
    UUID id,
    String title,
    String description,
    TaskStatus status,
    Instant deadline,
    UUID ownerId,
    UUID assigneeId,
    boolean overdue,
    boolean late,
    Set<String> tags,
    List<TaskHistoryResponse> histories
) {
}
