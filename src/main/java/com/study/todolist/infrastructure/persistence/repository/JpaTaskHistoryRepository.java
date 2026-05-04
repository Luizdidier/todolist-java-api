package com.study.todolist.infrastructure.persistence.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.study.todolist.infrastructure.persistence.entity.TaskHistoryEntity;

public interface JpaTaskHistoryRepository extends JpaRepository<TaskHistoryEntity, UUID> {
    List<TaskHistoryEntity> findByTaskIdOrderByChangedAtAsc(UUID taskId);

    void deleteByTaskId(UUID taskId);
}
