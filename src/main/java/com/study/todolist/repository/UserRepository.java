package com.study.todolist.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import com.study.todolist.model.User;

public interface UserRepository extends CrudRepository<User, UUID> {

    Optional<User> findByEmail(String email);
} 