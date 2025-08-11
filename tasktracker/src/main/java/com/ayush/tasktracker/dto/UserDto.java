package com.ayush.tasktracker.dto;

import java.util.UUID;

public record UserDto(
        UUID id,
        String username,
        String email,
        String password,
        String message
) {
}
