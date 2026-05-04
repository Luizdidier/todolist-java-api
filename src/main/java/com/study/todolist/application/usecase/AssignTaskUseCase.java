package com.study.todolist.application.usecase;

import java.time.Clock;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.study.todolist.application.dto.task.AssignTaskRequest;
import com.study.todolist.domain.exception.NotFoundException;
import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.repository.TaskRepository;
import com.study.todolist.domain.repository.UserRepository;

@Service
public class AssignTaskUseCase {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final Clock clock;

    public AssignTaskUseCase(TaskRepository taskRepository, UserRepository userRepository, Clock clock) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.clock = clock;
    }

    public Task execute(UUID taskId, AssignTaskRequest request, String actorEmail) {
        var actor = userRepository.findByEmail(actorEmail)
            .orElseThrow(() -> new NotFoundException("User not found"));
        var assignee = userRepository.findById(request.assigneeId())
            .orElseThrow(() -> new NotFoundException("Assignee not found"));

        Task task = taskRepository.findById(taskId)
            .orElseThrow(() -> new NotFoundException("Task not found"));
        task.validateOwner(actor.getId());
        task.assignTo(assignee.getId(), actor.getId(), clock.instant());
        return taskRepository.save(task);
    }
}
