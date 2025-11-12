package com.example.user_service.service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.user_service.dto.Auth.AuthRequestDto;
import com.example.user_service.dto.Auth.AuthResponseDto;
import com.example.user_service.dto.Auth.RegisterRequestDto;
import com.example.user_service.entity.RefreshToken;
import com.example.user_service.entity.User;
import com.example.user_service.mapper.AuthMapper;
import com.example.user_service.repository.RefreshTokenRepository;
import com.example.user_service.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final AuthMapper authMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // -------------------- REGISTER --------------------
    @Transactional
    public void register(RegisterRequestDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = authMapper.toUser(dto, passwordEncoder);
        userRepository.save(user);

    }

    // -------------------- LOGIN --------------------
    @Transactional
    public AuthResponseDto login(AuthRequestDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = createAndSaveRefreshToken(user);

        return buildAuthResponse(accessToken, refreshToken);
    }

    // -------------------- REFRESH TOKEN --------------------
    @Transactional
    public AuthResponseDto refresh(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now()) || refreshToken.isRevoked()) {
            throw new IllegalArgumentException("Refresh token expired or revoked");
        }

        User user = refreshToken.getUser();
        String newAccessToken = jwtService.generateAccessToken(user);
        String newRefreshToken = createAndSaveRefreshToken(user);

        return buildAuthResponse(newAccessToken, newRefreshToken);
    }
    // ---------------------- LOG OUT --------------------------
    @Transactional
    public void logout(String refreshTokenValue) {
        if (refreshTokenValue == null || refreshTokenValue.isBlank()) {
            throw new IllegalArgumentException("Refresh token is required for logout");
        }

        refreshTokenRepository.findByToken(refreshTokenValue)
                .ifPresentOrElse(
                        token -> refreshTokenRepository.delete(token),
                        () -> {
                            throw new IllegalArgumentException("Invalid or expired refresh token");
                        }
                );
    }
    
    // -------------------- PRIVATE HELPERS --------------------
    private String createAndSaveRefreshToken(User user) {
    	refreshTokenRepository.deleteAllByUser(user);
        String token = UUID.randomUUID().toString();
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(token)
                .expiryDate(LocalDateTime.now().plusSeconds(7 * 24 * 60 * 60)) // 7 days
                .revoked(false)
                .build();
        refreshTokenRepository.save(refreshToken);
        return token;
    }

    private AuthResponseDto buildAuthResponse(String accessToken, String refreshToken) {
        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(900) // 15 minutes
                .build();
    }
}
