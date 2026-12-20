package com.mindvault.dto;

public record RegisterUserRequest(
        String username,
        String email,
        String password
) {
}
