package com.example.auth_service.service;

import com.example.auth_service.dto.LoginRequestDTO;
import com.example.auth_service.model.user;
import com.example.auth_service.util.jwtUtil;
import io.jsonwebtoken.JwtException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class authService
{
    private final UserService UserService;
    private final PasswordEncoder passwordEncoder;
    private final jwtUtil jwtUtil;

    public authService(UserService userService, PasswordEncoder passwordEncoder, jwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.UserService = userService;
    }

    public Optional<String> autheticate(LoginRequestDTO loginRequestDTO)
    {
      Optional<String>  token = UserService.findByEmail(loginRequestDTO.getEmail())
                                .filter(u -> passwordEncoder.matches(loginRequestDTO.getPassword(), u.getPassword()))
                                .map(u-> jwtUtil.generateToken(u.getEmail(), u.getRole()));

                                return token;

    }

    public boolean validateToken(String substring) {
            try {
                jwtUtil.validateToken(substring);
                return true;
            } catch (JwtException e) {
                return false;
            }
    }
}
