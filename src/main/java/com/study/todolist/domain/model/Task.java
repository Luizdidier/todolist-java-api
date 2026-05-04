package com.study.todolist.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import com.study.todolist.domain.enums.TaskStatus;
import com.study.todolist.domain.exception.BusinessException;
import com.study.todolist.domain.exception.ForbiddenOperationException;
import com.study.todolist.domain.exception.InvalidTaskTransitionException;

public class Task {
    private UUID id;
    private String title;
    private String description;
    private TaskStatus status;
    private Instant deadline;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant completedAt;
    private boolean late;
    private UUID ownerId;
    private UUID assigneeId;
    private final Set<Tag> tags = new LinkedHashSet<>();
    private final List<TaskHistory> histories = new ArrayList<>();

    public Task() {
    }

    public static Task create(String title, String description, Instant deadline, UUID ownerId, Instant now) {
        Task task = new Task();
        task.ownerId = ownerId;
        task.status = TaskStatus.PENDING;
        task.createdAt = now;
        task.updatedAt = now;
        task.title = normalizeRequired(title, "Task title is required");
        task.description = description == null ? null : description.trim();
        task.setDeadline(deadline, now);
        return task;
    }

    public void updateDetails(String title, String description, Instant deadline, Instant now) {
        this.title = normalizeRequired(title, "Task title is required");
        this.description = description == null ? null : description.trim();
        setDeadline(deadline, now);
        this.updatedAt = now;
    }

    public TaskHistory changeStatus(TaskStatus newStatus, UUID changedByUserId, Instant now) {
        validateTransition(newStatus);
        TaskStatus previous = this.status;
        this.status = newStatus;
        this.updatedAt = now;

        if (newStatus == TaskStatus.DONE) {
            this.completedAt = now;
            this.late = isDeadlineExceeded(now);
        }

        return new TaskHistory(null, this.id, previous, newStatus, changedByUserId, now, this.late ? "Completed late" : "Status changed");
    }

    public void assignTo(UUID assigneeId, UUID changedByUserId, Instant now) {
        validateOwner(changedByUserId);
        this.assigneeId = assigneeId;
        this.updatedAt = now;
    }

    public void replaceTags(Collection<Tag> tags) {
        this.tags.clear();
        if (tags != null) {
            this.tags.addAll(tags);
        }
    }

    public void addHistory(TaskHistory history) {
        if (history != null) {
            this.histories.add(history);
        }
    }

    public void validateOwner(UUID actorId) {
        if (!Objects.equals(this.ownerId, actorId)) {
            throw new ForbiddenOperationException("Only the owner can modify this task");
        }
    }

    public boolean isOverdue(Instant now) {
        return deadline != null && now.isAfter(deadline) && status != TaskStatus.DONE;
    }

    private boolean isDeadlineExceeded(Instant now) {
        return deadline != null && now.isAfter(deadline);
    }

    private void setDeadline(Instant deadline, Instant now) {
        if (deadline != null && deadline.isBefore(now)) {
            throw new BusinessException("Deadline cannot be in the past");
        }
        this.deadline = deadline;
    }

    private void validateTransition(TaskStatus newStatus) {
        if (newStatus == null) {
            throw new BusinessException("Task status is required");
        }
        if (newStatus == this.status) {
            throw new BusinessException("Task is already in the requested status");
        }
        if (this.status == TaskStatus.PENDING && newStatus == TaskStatus.DONE) {
            throw new InvalidTaskTransitionException("Task cannot go directly from PENDING to DONE");
        }
        if (this.status == TaskStatus.DONE) {
            throw new InvalidTaskTransitionException("Completed tasks cannot change status");
        }
        if (this.status == TaskStatus.PENDING && newStatus != TaskStatus.IN_PROGRESS) {
            throw new InvalidTaskTransitionException("PENDING tasks can only move to IN_PROGRESS");
        }
        if (this.status == TaskStatus.IN_PROGRESS && newStatus != TaskStatus.DONE) {
            throw new InvalidTaskTransitionException("IN_PROGRESS tasks can only move to DONE");
        }
    }

    private static String normalizeRequired(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new BusinessException(message);
        }
        return value.trim();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Instant getDeadline() {
        return deadline;
    }

    public void setDeadline(Instant deadline) {
        this.deadline = deadline;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(Instant completedAt) {
        this.completedAt = completedAt;
    }

    public boolean isLate() {
        return late;
    }

    public void setLate(boolean late) {
        this.late = late;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(UUID ownerId) {
        this.ownerId = ownerId;
    }

    public UUID getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(UUID assigneeId) {
        this.assigneeId = assigneeId;
    }

    public Set<Tag> getTags() {
        return tags;
    }

    public List<TaskHistory> getHistories() {
        return histories;
    }
}
