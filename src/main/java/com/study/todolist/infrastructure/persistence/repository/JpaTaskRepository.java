package com.study.todolist.infrastructure.persistence.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.study.todolist.infrastructure.persistence.entity.TaskEntity;

public interface JpaTaskRepository extends JpaRepository<TaskEntity, UUID> {
    List<TaskEntity> findDistinctByOwnerIdOrAssigneeId(UUID ownerId, UUID assigneeId);
}
