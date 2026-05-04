package com.study.todolist.application.usecase;

import java.time.Clock;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.study.todolist.application.dto.task.UpdateTaskRequest;
import com.study.todolist.domain.exception.NotFoundException;
import com.study.todolist.domain.model.Tag;
import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.repository.TagRepository;
import com.study.todolist.domain.repository.TaskRepository;
import com.study.todolist.domain.repository.UserRepository;

@Service
public class UpdateTaskUseCase {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final Clock clock;

    public UpdateTaskUseCase(TaskRepository taskRepository, UserRepository userRepository, TagRepository tagRepository, Clock clock) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
        this.clock = clock;
    }

    public Task execute(UUID taskId, UpdateTaskRequest request, String actorEmail) {
        Task task = loadOwnedTask(taskId, actorEmail);
        task.updateDetails(request.title(), request.description(), request.deadline(), clock.instant());
        task.replaceTags(resolveTags(request.tags()));
        return taskRepository.save(task);
    }

    private Task loadOwnedTask(UUID taskId, String actorEmail) {
        var actor = userRepository.findByEmail(actorEmail)
            .orElseThrow(() -> new NotFoundException("User not found"));
        var task = taskRepository.findById(taskId)
            .orElseThrow(() -> new NotFoundException("Task not found"));
        task.validateOwner(actor.getId());
        return task;
    }

    private Set<Tag> resolveTags(Set<String> tagNames) {
        if (tagNames == null || tagNames.isEmpty()) {
            return Set.of();
        }

        Set<Tag> resolved = new LinkedHashSet<>();
        for (String rawName : tagNames) {
            String normalized = rawName.trim().toLowerCase(Locale.ROOT);
            Tag tag = tagRepository.findByName(normalized)
                .orElseGet(() -> tagRepository.save(Tag.of(normalized)));
            resolved.add(tag);
        }
        return resolved;
    }
}
