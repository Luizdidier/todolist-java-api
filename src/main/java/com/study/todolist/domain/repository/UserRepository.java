package com.study.todolist.domain.repository;

import java.util.Optional;
import java.util.UUID;

import com.study.todolist.domain.model.User;

public interface UserRepository {
    Optional<User> findById(UUID id);

    Optional<User> findByEmail(String email);

    User save(User user);
}
