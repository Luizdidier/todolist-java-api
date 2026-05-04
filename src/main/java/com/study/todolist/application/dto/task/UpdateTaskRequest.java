package com.study.todolist.application.dto.task;

import java.time.Instant;
import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
    @NotBlank String title,
    String description,
    Instant deadline,
    @Size(max = 20) Set<@NotBlank String> tags
) {
}
