package com.study.todolist.application.dto.task;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record AssignTaskRequest(@NotNull UUID assigneeId) {
}
