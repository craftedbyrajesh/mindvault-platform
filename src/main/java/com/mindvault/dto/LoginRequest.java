package com.mindvault.dto;

public record LoginRequest(
        String username,
        String password
) {
}
