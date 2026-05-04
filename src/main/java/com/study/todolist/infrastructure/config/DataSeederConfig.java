package com.study.todolist.infrastructure.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.study.todolist.application.port.PasswordHasher;
import com.study.todolist.domain.model.User;
import com.study.todolist.domain.repository.UserRepository;

@Configuration
public class DataSeederConfig {
    @Bean
    CommandLineRunner seedDefaultUser(UserRepository userRepository, PasswordHasher passwordHasher) {
        return args -> {
            if (userRepository.findByEmail("admin@admin.com").isEmpty()) {
                var user = new User();
                user.setEmail("admin@admin.com");
                user.setName("Admin");
                user.setPassword(passwordHasher.encode("123456"));
                userRepository.save(user);
            }
        };
    }
}
