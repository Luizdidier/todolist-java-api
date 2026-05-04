package com.study.todolist.application.usecase;

import java.time.Clock;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.study.todolist.application.dto.task.CreateTaskRequest;
import com.study.todolist.domain.exception.NotFoundException;
import com.study.todolist.domain.model.Tag;
import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.repository.TagRepository;
import com.study.todolist.domain.repository.TaskRepository;
import com.study.todolist.domain.repository.UserRepository;

@Service
public class CreateTaskUseCase {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final Clock clock;

    public CreateTaskUseCase(TaskRepository taskRepository, UserRepository userRepository, TagRepository tagRepository, Clock clock) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
        this.clock = clock;
    }

    public Task execute(CreateTaskRequest request, String ownerEmail) {
        var owner = userRepository.findByEmail(ownerEmail)
            .orElseThrow(() -> new NotFoundException("Owner not found"));

        Task task = Task.create(request.title(), request.description(), request.deadline(), owner.getId(), clock.instant());

        if (request.assigneeId() != null) {
            userRepository.findById(request.assigneeId())
                .orElseThrow(() -> new NotFoundException("Assignee not found"));
            task.setAssigneeId(request.assigneeId());
        }

        task.replaceTags(resolveTags(request.tags()));
        return taskRepository.save(task);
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
