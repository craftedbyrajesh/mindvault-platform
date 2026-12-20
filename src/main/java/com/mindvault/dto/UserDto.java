package com.mindvault.dto;

import com.mindvault.entity.Role;

public record UserDto(
        Long id,
        String username,
        String email,
        Role role
) {
}
