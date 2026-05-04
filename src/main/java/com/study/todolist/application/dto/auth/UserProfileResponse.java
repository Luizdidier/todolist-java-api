package com.study.todolist.application.dto.auth;

import java.util.UUID;

public record UserProfileResponse(UUID id, String name, String email) {
}
