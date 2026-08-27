package com.ideasorganizer.backend.service;

import com.ideasorganizer.backend.dto.auth.AuthResponse;
import com.ideasorganizer.backend.dto.auth.RequestDto;
import com.ideasorganizer.backend.mapper.UserMapper;
import com.ideasorganizer.backend.model.User;
import com.ideasorganizer.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    @Override
    public AuthResponse register(RequestDto request) {
        String email = request.getEmail();
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already used");
        }

        LocalDateTime now = LocalDateTime.now();
        User user = User.builder()
                        .username(request.getUsername())
                        .email(email)
                        .password(passwordEncoder.encode(request.getPassword()))
                        .createdAt(now)
                        .updatedAt(now)
                        .build();

        userRepository.save(user);

        return new AuthResponse(jwtService.generateToken(email), userMapper.toDto(user));
    }

    @Override
    public AuthResponse login(RequestDto request) {
        String email = request.getEmail();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadCredentialsException("Email or password invalid"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Email or password invalid");
        }

        return new AuthResponse(jwtService.generateToken(email), userMapper.toDto(user));
    }
}
