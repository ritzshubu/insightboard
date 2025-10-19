package com.insightboard.dto;

import com.insightboard.entity.Role;

public record AuthResponse(
    String token,
    String type,
    Long id,
    String name,
    String email,
    Role role
) {
    public static AuthResponse of(String token, com.insightboard.entity.User user) {
        return new AuthResponse(
            token,
            "Bearer",
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole()
        );
    }
}
