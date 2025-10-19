package com.insightboard.dto;

import com.insightboard.entity.Role;

import java.time.LocalDateTime;

public record UserResponse(
    Long id,
    String name,
    String email,
    Role role,
    Boolean enabled,
    LocalDateTime createdAt
) {
    public static UserResponse of(com.insightboard.entity.User user) {
        return new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole(),
            user.getEnabled(),
            user.getCreatedAt()
        );
    }
}
