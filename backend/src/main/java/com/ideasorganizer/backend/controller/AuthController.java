package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.auth.AuthResponse;
import com.ideasorganizer.backend.dto.auth.RequestDto;
import com.ideasorganizer.backend.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RequestDto request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody RequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
