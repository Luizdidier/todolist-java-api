package com.study.todolist.presentation.controller;

import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.todolist.application.dto.task.AssignTaskRequest;
import com.study.todolist.application.dto.task.CreateTaskRequest;
import com.study.todolist.application.dto.task.TaskResponse;
import com.study.todolist.application.dto.task.UpdateTaskRequest;
import com.study.todolist.application.dto.task.UpdateTaskStatusRequest;
import com.study.todolist.application.usecase.AssignTaskUseCase;
import com.study.todolist.application.usecase.CreateTaskUseCase;
import com.study.todolist.application.usecase.ListTasksByUserUseCase;
import com.study.todolist.application.usecase.UpdateTaskStatusUseCase;
import com.study.todolist.application.usecase.UpdateTaskUseCase;
import com.study.todolist.presentation.mapper.TaskResponseMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final CreateTaskUseCase createTaskUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;
    private final UpdateTaskStatusUseCase updateTaskStatusUseCase;
    private final AssignTaskUseCase assignTaskUseCase;
    private final ListTasksByUserUseCase listTasksByUserUseCase;
    private final TaskResponseMapper taskResponseMapper;

    public TaskController(
        CreateTaskUseCase createTaskUseCase,
        UpdateTaskUseCase updateTaskUseCase,
        UpdateTaskStatusUseCase updateTaskStatusUseCase,
        AssignTaskUseCase assignTaskUseCase,
        ListTasksByUserUseCase listTasksByUserUseCase,
        TaskResponseMapper taskResponseMapper
    ) {
        this.createTaskUseCase = createTaskUseCase;
        this.updateTaskUseCase = updateTaskUseCase;
        this.updateTaskStatusUseCase = updateTaskStatusUseCase;
        this.assignTaskUseCase = assignTaskUseCase;
        this.listTasksByUserUseCase = listTasksByUserUseCase;
        this.taskResponseMapper = taskResponseMapper;
    }

    @PostMapping
    public TaskResponse create(@Valid @RequestBody CreateTaskRequest request, Authentication authentication) {
        return taskResponseMapper.toResponse(createTaskUseCase.execute(request, authentication.getName()));
    }

    @PutMapping("/{taskId}")
    public TaskResponse update(@PathVariable UUID taskId, @Valid @RequestBody UpdateTaskRequest request, Authentication authentication) {
        return taskResponseMapper.toResponse(updateTaskUseCase.execute(taskId, request, authentication.getName()));
    }

    @PatchMapping("/{taskId}/status")
    public TaskResponse updateStatus(@PathVariable UUID taskId, @Valid @RequestBody UpdateTaskStatusRequest request, Authentication authentication) {
        return taskResponseMapper.toResponse(updateTaskStatusUseCase.execute(taskId, request, authentication.getName()));
    }

    @PatchMapping("/{taskId}/assign")
    public TaskResponse assign(@PathVariable UUID taskId, @Valid @RequestBody AssignTaskRequest request, Authentication authentication) {
        return taskResponseMapper.toResponse(assignTaskUseCase.execute(taskId, request, authentication.getName()));
    }

    @GetMapping("/me")
    public java.util.List<TaskResponse> listMine(Authentication authentication) {
        return taskResponseMapper.toResponseList(listTasksByUserUseCase.execute(authentication.getName()));
    }
}
