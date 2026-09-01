package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.auth.AuthResponse;
import com.ideasorganizer.backend.dto.auth.RefreshTokenRequest;
import com.ideasorganizer.backend.dto.auth.RequestDto;
import com.ideasorganizer.backend.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Auth", description = "Manage user registration, authentication and token lifecycle")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Create a new user account",
            description = "Registers a new user and returns an access token together with a refresh token.")
    @SecurityRequirements
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User registered successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid registration request", content = @Content)
    })
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RequestDto request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @Operation(summary = "Login and obtain authentication tokens",
            description = "Authenticates a user using their email and password and returns an access token and a refresh token.")
    @SecurityRequirements
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Authentication successful", content = @Content),
            @ApiResponse(responseCode = "401", description = "Email or password invalid", content = @Content)
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody RequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @Operation(summary = "Refresh an access token",
            description = "Exchanges a valid refresh token for a new access token and a rotated refresh token.")
    @SecurityRequirements
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Token refreshed successfully", content = @Content),
            @ApiResponse(responseCode = "401", description = "Refresh token invalid or expired", content = @Content)
    })
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refresh(request.refreshToken()));
    }

    @Operation(summary = "Logout",
            description = "Revokes the provided refresh token.")
    @SecurityRequirements
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Logout successful", content = @Content),
            @ApiResponse(responseCode = "401", description = "Refresh token invalid", content = @Content)
    })
    @PostMapping("/logout")
    public void logout(@RequestBody RefreshTokenRequest request) {
        authService.logout(request.refreshToken());
    }
}
