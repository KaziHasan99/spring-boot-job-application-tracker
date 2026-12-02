package com.example.jobtracker.service;

import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import com.example.jobtracker.security.JwtService;
import com.example.jobtracker.dto.LoginRequest;
import com.example.jobtracker.dto.LoginResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        String email = request.getEmail().trim().toLowerCase(Locale.ROOT);

        String rawPassword = request.getPassword();

        if (rawPassword.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Password must not exceed 72 bytes");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        email, rawPassword));

        String token = jwtService.generateToken(email);

        return new LoginResponse(token);
    }
}
