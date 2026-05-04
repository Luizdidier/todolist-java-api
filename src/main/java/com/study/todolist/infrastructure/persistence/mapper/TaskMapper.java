package com.study.todolist.infrastructure.persistence.mapper;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.model.Tag;
import com.study.todolist.infrastructure.persistence.entity.TaskEntity;
import com.study.todolist.infrastructure.persistence.entity.TaskHistoryEntity;

public final class TaskMapper {
    private TaskMapper() {
    }

    public static Task toDomain(TaskEntity entity, List<TaskHistoryEntity> histories) {
        if (entity == null) {
            return null;
        }
        Task task = new Task();
        task.setId(entity.getId());
        task.setTitle(entity.getTitle());
        task.setDescription(entity.getDescription());
        task.setStatus(entity.getStatus());
        task.setDeadline(entity.getDeadline());
        task.setCreatedAt(entity.getCreatedAt());
        task.setUpdatedAt(entity.getUpdatedAt());
        task.setCompletedAt(entity.getCompletedAt());
        task.setLate(entity.isLate());
        task.setOwnerId(entity.getOwnerId());
        task.setAssigneeId(entity.getAssigneeId());
        task.replaceTags(TagMapper.toDomainSet(entity.getTags()));
        if (histories != null) {
            for (TaskHistoryEntity historyEntity : histories) {
                task.addHistory(TaskHistoryMapper.toDomain(historyEntity));
            }
        }
        return task;
    }

    public static TaskEntity toEntity(Task domain) {
        if (domain == null) {
            return null;
        }
        TaskEntity entity = new TaskEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setDescription(domain.getDescription());
        entity.setStatus(domain.getStatus());
        entity.setDeadline(domain.getDeadline());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        entity.setCompletedAt(domain.getCompletedAt());
        entity.setLate(domain.isLate());
        entity.setOwnerId(domain.getOwnerId());
        entity.setAssigneeId(domain.getAssigneeId());
        entity.setTags(TagMapper.toEntitySet(domain.getTags()));
        return entity;
    }

    public static Set<Tag> copyTags(Set<Tag> tags) {
        return tags == null ? Set.of() : new LinkedHashSet<>(tags);
    }
}
