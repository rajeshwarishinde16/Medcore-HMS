package com.watchspace.backendapiapplication.auth;

import com.watchspace.backendapiapplication.auth.dto.AuthResponse;
import com.watchspace.backendapiapplication.auth.dto.LoginRequest;
import com.watchspace.backendapiapplication.auth.dto.RefreshRequest;
import com.watchspace.backendapiapplication.auth.dto.RegisterRequest;
import com.watchspace.backendapiapplication.users.Role;
import com.watchspace.backendapiapplication.users.User;
import com.watchspace.backendapiapplication.users.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HexFormat;

    @Service
    @RequiredArgsConstructor
    public class AuthService {

        private final UserRepository userRepository;
        private final RefreshTokenRepository refreshTokenRepository;
        private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;

        @Value("${app.jwt.refresh-token-expiration-days}")
        private long refreshDays;

        @Transactional
        public AuthResponse register(RegisterRequest request) {
            if (userRepository.existsByEmail(request.email())) {
                throw new IllegalArgumentException("Email already registered");
            }
            User user = User.builder()
                    .displayName(request.displayName())
                    .email(request.email().toLowerCase())
                    .passwordHash(passwordEncoder.encode(request.passwordHash()))
                    .role(Role.VIEWER)
                    .build();
            userRepository.save(user);
            return createTokens(user);
        }

        @Transactional
        public AuthResponse login(LoginRequest request) {
            User user = userRepository.findByEmail(request.email().toLowerCase())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
            if (!passwordEncoder.matches(request.passwordHash(), user.getPasswordHash())) {
                throw new IllegalArgumentException("Invalid email or password");
            }
            return createTokens(user);
        }

        @Transactional
        public AuthResponse refresh(RefreshRequest request) {
            RefreshToken token = refreshTokenRepository.findByTokenHash(hash(request.refreshToken()))
                    .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));
            if (token.isRevoked() || token.getExpiresAt().isBefore(LocalDateTime.now())) {
                throw new IllegalArgumentException("Refresh token expired");
            }
            token.setRevoked(true); // rotation: old token one-time use
            return createTokens(token.getUser());
        }

        private AuthResponse createTokens(User user) {
            String accessToken = jwtService.generateAccessToken(user);
            String refreshToken = generateRefreshToken();

            refreshTokenRepository.save(RefreshToken.builder()
                    .user(user)
                    .tokenHash(hash(refreshToken))
                    .expiresAt(LocalDateTime.now().plusDays(refreshDays))
                    .revoked(false)
                    .build());

            return new AuthResponse(accessToken, refreshToken, user.getId(),  user.getEmail(), user.getDisplayName(), user.getRole());
        }

        private String generateRefreshToken() {
            byte[] bytes = new byte[32];
            new SecureRandom().nextBytes(bytes);
            return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        }

        private String hash(String value) {
            try {
                byte[] digest = MessageDigest.getInstance("SHA-256")
                        .digest(value.getBytes(StandardCharsets.UTF_8));
                return HexFormat.of().formatHex(digest);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
}
