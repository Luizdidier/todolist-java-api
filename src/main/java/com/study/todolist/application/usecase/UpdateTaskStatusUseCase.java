package com.study.todolist.application.usecase;

import java.time.Clock;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.study.todolist.application.dto.task.UpdateTaskStatusRequest;
import com.study.todolist.domain.exception.NotFoundException;
import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.repository.TaskRepository;
import com.study.todolist.domain.repository.UserRepository;

@Service
public class UpdateTaskStatusUseCase {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final Clock clock;

    public UpdateTaskStatusUseCase(TaskRepository taskRepository, UserRepository userRepository, Clock clock) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.clock = clock;
    }

    public Task execute(UUID taskId, UpdateTaskStatusRequest request, String actorEmail) {
        var actor = userRepository.findByEmail(actorEmail)
            .orElseThrow(() -> new NotFoundException("User not found"));

        Task task = taskRepository.findById(taskId)
            .orElseThrow(() -> new NotFoundException("Task not found"));
        task.validateOwner(actor.getId());

        task.addHistory(task.changeStatus(request.status(), actor.getId(), clock.instant()));
        return taskRepository.save(task);
    }
}
