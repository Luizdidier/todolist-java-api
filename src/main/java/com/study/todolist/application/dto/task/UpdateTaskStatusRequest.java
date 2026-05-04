package com.study.todolist.application.dto.task;

import com.study.todolist.domain.enums.TaskStatus;

import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(@NotNull TaskStatus status) {
}
