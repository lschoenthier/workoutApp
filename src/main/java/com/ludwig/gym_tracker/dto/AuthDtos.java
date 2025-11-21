package com.ludwig.gym_tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class AuthDtos {
    public record RegisterRequest(
            @NotBlank String username,
            @NotBlank @Size(min = 6) String password
    ) {}

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password
    ) {}

    public record LoginResponse(boolean success) {}

    public record MeResponse(int userId, String username) {}

    private AuthDtos() {}
}
