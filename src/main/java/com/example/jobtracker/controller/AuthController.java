package com.example.jobtracker.controller;

import com.example.jobtracker.dto.LoginRequest;
import com.example.jobtracker.dto.LoginResponse;
import com.example.jobtracker.service.AuthService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}
