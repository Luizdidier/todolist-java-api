package com.study.todolist.auth;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.study.todolist.repository.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserAuthenticated loadUserByUsername(String email) {
        return userRepository.findByEmail(email)
            .map(UserAuthenticated::new)
            .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
}
