package com.study.todolist.domain.model;

import java.time.Instant;
import java.util.UUID;

import com.study.todolist.domain.enums.TaskStatus;

public class TaskHistory {
    private UUID id;
    private UUID taskId;
    private TaskStatus fromStatus;
    private TaskStatus toStatus;
    private UUID changedByUserId;
    private Instant changedAt;
    private String note;

    public TaskHistory() {
    }

    public TaskHistory(UUID id, UUID taskId, TaskStatus fromStatus, TaskStatus toStatus, UUID changedByUserId, Instant changedAt, String note) {
        this.id = id;
        this.taskId = taskId;
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
        this.changedByUserId = changedByUserId;
        this.changedAt = changedAt;
        this.note = note;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getTaskId() {
        return taskId;
    }

    public void setTaskId(UUID taskId) {
        this.taskId = taskId;
    }

    public TaskStatus getFromStatus() {
        return fromStatus;
    }

    public void setFromStatus(TaskStatus fromStatus) {
        this.fromStatus = fromStatus;
    }

    public TaskStatus getToStatus() {
        return toStatus;
    }

    public void setToStatus(TaskStatus toStatus) {
        this.toStatus = toStatus;
    }

    public UUID getChangedByUserId() {
        return changedByUserId;
    }

    public void setChangedByUserId(UUID changedByUserId) {
        this.changedByUserId = changedByUserId;
    }

    public Instant getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Instant changedAt) {
        this.changedAt = changedAt;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
