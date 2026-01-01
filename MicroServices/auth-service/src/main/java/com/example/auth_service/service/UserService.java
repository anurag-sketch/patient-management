package com.example.auth_service.service;

import com.example.auth_service.model.user;
import com.example.auth_service.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<user> findByEmail(String email) {
        // Implementation goes here
        return userRepository.findByEmail(email);
    }
}
