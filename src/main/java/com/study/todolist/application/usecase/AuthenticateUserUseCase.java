package com.study.todolist.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.study.todolist.application.dto.auth.AuthResponse;
import com.study.todolist.application.dto.auth.LoginRequest;
import com.study.todolist.application.port.PasswordHasher;
import com.study.todolist.application.port.TokenIssuer;
import com.study.todolist.domain.exception.UnauthorizedOperationException;
import com.study.todolist.domain.repository.UserRepository;

@Service
public class AuthenticateUserUseCase {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TokenIssuer tokenIssuer;

    public AuthenticateUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher, TokenIssuer tokenIssuer) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.tokenIssuer = tokenIssuer;
    }

    public AuthResponse execute(LoginRequest request) {
        var user = userRepository.findByEmail(request.email())
            .orElseThrow(() -> new UnauthorizedOperationException("Invalid credentials"));

        if (!passwordHasher.matches(request.password(), user.getPassword())) {
            throw new UnauthorizedOperationException("Invalid credentials");
        }

        var token = tokenIssuer.issueToken(user.getEmail(), List.of("user"));
        return new AuthResponse(token, "Bearer");
    }
}
