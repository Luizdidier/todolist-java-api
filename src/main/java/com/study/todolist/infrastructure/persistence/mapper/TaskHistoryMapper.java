package com.study.todolist.infrastructure.persistence.mapper;

import com.study.todolist.domain.model.TaskHistory;
import com.study.todolist.infrastructure.persistence.entity.TaskHistoryEntity;

public final class TaskHistoryMapper {
    private TaskHistoryMapper() {
    }

    public static TaskHistory toDomain(TaskHistoryEntity entity) {
        if (entity == null) {
            return null;
        }
        TaskHistory history = new TaskHistory();
        history.setId(entity.getId());
        history.setTaskId(entity.getTaskId());
        history.setFromStatus(entity.getFromStatus());
        history.setToStatus(entity.getToStatus());
        history.setChangedByUserId(entity.getChangedByUserId());
        history.setChangedAt(entity.getChangedAt());
        history.setNote(entity.getNote());
        return history;
    }

    public static TaskHistoryEntity toEntity(TaskHistory domain) {
        if (domain == null) {
            return null;
        }
        TaskHistoryEntity entity = new TaskHistoryEntity();
        entity.setId(domain.getId());
        entity.setTaskId(domain.getTaskId());
        entity.setFromStatus(domain.getFromStatus());
        entity.setToStatus(domain.getToStatus());
        entity.setChangedByUserId(domain.getChangedByUserId());
        entity.setChangedAt(domain.getChangedAt());
        entity.setNote(domain.getNote());
        return entity;
    }
}
