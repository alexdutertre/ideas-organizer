package com.ideasorganizer.backend.dto.auth;

import com.ideasorganizer.backend.dto.UserDto;

public record AuthResponse(String token, String refreshToken, UserDto user) {}