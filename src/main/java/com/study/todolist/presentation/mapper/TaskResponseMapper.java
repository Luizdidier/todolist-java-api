package com.study.todolist.presentation.mapper;

import java.time.Clock;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.study.todolist.application.dto.task.TaskHistoryResponse;
import com.study.todolist.application.dto.task.TaskResponse;
import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.model.TaskHistory;

@Component
public class TaskResponseMapper {
    private final Clock clock;

    public TaskResponseMapper(Clock clock) {
        this.clock = clock;
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getDeadline(),
            task.getOwnerId(),
            task.getAssigneeId(),
            task.isOverdue(clock.instant()),
            task.isLate(),
            task.getTags().stream().map(tag -> tag.getName()).collect(Collectors.toCollection(java.util.LinkedHashSet::new)),
            task.getHistories().stream().map(this::toHistoryResponse).toList()
        );
    }

    public List<TaskResponse> toResponseList(List<Task> tasks) {
        return tasks.stream().map(this::toResponse).toList();
    }

    private TaskHistoryResponse toHistoryResponse(TaskHistory history) {
        return new TaskHistoryResponse(
            history.getId(),
            history.getFromStatus(),
            history.getToStatus(),
            history.getChangedByUserId(),
            history.getChangedAt(),
            history.getNote()
        );
    }
}
