package com.ideasorganizer.backend.service;

import com.ideasorganizer.backend.dto.auth.AuthResponse;
import com.ideasorganizer.backend.dto.auth.RequestDto;

public interface AuthService {
    
    AuthResponse register(RequestDto request);

    AuthResponse login(RequestDto request);

    AuthResponse refresh(String refreshToken);

    void logout(String refreshToken);
}