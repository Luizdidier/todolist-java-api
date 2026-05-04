package com.study.todolist.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.study.todolist.domain.model.Task;

public interface TaskRepository {
    Optional<Task> findById(UUID id);

    Task save(Task task);

    List<Task> findByUserId(UUID userId);
}
