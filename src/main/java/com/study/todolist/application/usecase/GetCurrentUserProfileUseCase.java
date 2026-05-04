package com.study.todolist.application.usecase;

import org.springframework.stereotype.Service;

import com.study.todolist.application.dto.auth.UserProfileResponse;
import com.study.todolist.domain.exception.NotFoundException;
import com.study.todolist.domain.repository.UserRepository;

@Service
public class GetCurrentUserProfileUseCase {
    private final UserRepository userRepository;

    public GetCurrentUserProfileUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserProfileResponse execute(String email) {
        var user = userRepository.findByEmail(email)
            .orElseThrow(() -> new NotFoundException("User not found"));

        return new UserProfileResponse(user.getId(), user.getName(), user.getEmail());
    }
}
