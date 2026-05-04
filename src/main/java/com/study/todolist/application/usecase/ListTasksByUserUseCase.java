package com.study.todolist.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.study.todolist.domain.exception.NotFoundException;
import com.study.todolist.domain.model.Task;
import com.study.todolist.domain.repository.TaskRepository;
import com.study.todolist.domain.repository.UserRepository;

@Service
public class ListTasksByUserUseCase {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public ListTasksByUserUseCase(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public List<Task> execute(String userEmail) {
        var user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new NotFoundException("User not found"));
        return taskRepository.findByUserId(user.getId());
    }
}
