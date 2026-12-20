package com.mindvault.dto;

public record LoginResponse(
        String accessToken,
        UserDto user
) {
}
