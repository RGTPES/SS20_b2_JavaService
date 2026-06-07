package com.example.demo.ss20_b2_javaservice.controller;

import com.example.demo.ss20_b2_javaservice.dto.AuthResponse;
import com.example.demo.ss20_b2_javaservice.dto.LoginRequest;
import com.example.demo.ss20_b2_javaservice.dto.LogoutRequest;
import com.example.demo.ss20_b2_javaservice.dto.MessageResponse;
import com.example.demo.ss20_b2_javaservice.dto.RefreshRequest;
import com.example.demo.ss20_b2_javaservice.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gallery/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@Valid @RequestBody RefreshRequest request) {
        return authService.refresh(request);
    }

    @PostMapping("/logout")
    public MessageResponse logout(@RequestBody(required = false) LogoutRequest request) {
        return authService.logout(request);
    }
}
