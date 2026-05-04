package com.study.todolist.presentation.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.todolist.application.dto.auth.AuthResponse;
import com.study.todolist.application.dto.auth.LoginRequest;
import com.study.todolist.application.dto.auth.UserProfileResponse;
import com.study.todolist.application.usecase.AuthenticateUserUseCase;
import com.study.todolist.application.usecase.GetCurrentUserProfileUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class AuthController {
    private final AuthenticateUserUseCase authenticateUserUseCase;
    private final GetCurrentUserProfileUseCase getCurrentUserProfileUseCase;

    public AuthController(
        AuthenticateUserUseCase authenticateUserUseCase,
        GetCurrentUserProfileUseCase getCurrentUserProfileUseCase
    ) {
        this.authenticateUserUseCase = authenticateUserUseCase;
        this.getCurrentUserProfileUseCase = getCurrentUserProfileUseCase;
    }

    @PostMapping("/authenticate")
    public AuthResponse authenticate(@Valid @RequestBody LoginRequest request) {
        return authenticateUserUseCase.execute(request);
    }

    @GetMapping("/auth/me")
    public UserProfileResponse me(Authentication authentication) {
        return getCurrentUserProfileUseCase.execute(authentication.getName());
    }
}
