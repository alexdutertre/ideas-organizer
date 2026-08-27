package com.ideasorganizer.backend.service;

public interface JwtService {

    String generateToken(String email);
}
