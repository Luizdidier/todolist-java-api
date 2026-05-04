package com.study.todolist.application.dto.task;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskRequest(
    @NotBlank String title,
    String description,
    Instant deadline,
    UUID assigneeId,
    @Size(max = 20) Set<@NotBlank String> tags
) {
}
