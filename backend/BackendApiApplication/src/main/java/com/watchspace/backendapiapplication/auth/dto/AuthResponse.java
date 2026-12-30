package com.watchspace.backendapiapplication.auth.dto;

import com.watchspace.backendapiapplication.users.Role;

public record AuthResponse(
        String accessToken,
        String refreshToken,
        Long userId,
        String email,
        String displayName,
        Role role

) {}
