package com.watchspace.backendapiapplication.auth.dto;

import com.watchspace.backendapiapplication.users.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest (
    @NotBlank @Email String email,
    @NotBlank  @Size(min = 6) String passwordHash,
    @NotBlank  @Size(max = 100) String displayName,
    Role role
)
{}
