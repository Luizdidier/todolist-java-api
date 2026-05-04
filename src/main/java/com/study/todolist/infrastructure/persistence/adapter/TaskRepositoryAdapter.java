package com.study.todolist.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.repository.TaskRepository;
import com.study.todolist.infrastructure.persistence.entity.TaskEntity;
import com.study.todolist.infrastructure.persistence.mapper.TaskHistoryMapper;
import com.study.todolist.infrastructure.persistence.mapper.TaskMapper;
import com.study.todolist.infrastructure.persistence.repository.JpaTaskHistoryRepository;
import com.study.todolist.infrastructure.persistence.repository.JpaTaskRepository;

@Repository
@Transactional
public class TaskRepositoryAdapter implements TaskRepository {
    private final JpaTaskRepository jpaTaskRepository;
    private final JpaTaskHistoryRepository jpaTaskHistoryRepository;

    public TaskRepositoryAdapter(JpaTaskRepository jpaTaskRepository, JpaTaskHistoryRepository jpaTaskHistoryRepository) {
        this.jpaTaskRepository = jpaTaskRepository;
        this.jpaTaskHistoryRepository = jpaTaskHistoryRepository;
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return jpaTaskRepository.findById(id).map(this::toDomainWithHistory);
    }

    @Override
    public Task save(Task task) {
        TaskEntity saved = jpaTaskRepository.save(TaskMapper.toEntity(task));
        jpaTaskHistoryRepository.deleteByTaskId(saved.getId());
        if (!task.getHistories().isEmpty()) {
            jpaTaskHistoryRepository.saveAll(
                task.getHistories().stream().map(history -> {
                    history.setTaskId(saved.getId());
                    return TaskHistoryMapper.toEntity(history);
                }).toList()
            );
        }
        return toDomainWithHistory(saved);
    }

    @Override
    public List<Task> findByUserId(UUID userId) {
        return jpaTaskRepository.findDistinctByOwnerIdOrAssigneeId(userId, userId)
            .stream()
            .map(this::toDomainWithHistory)
            .toList();
    }

    private Task toDomainWithHistory(TaskEntity entity) {
        return TaskMapper.toDomain(entity, jpaTaskHistoryRepository.findByTaskIdOrderByChangedAtAsc(entity.getId()));
    }
}
