package com.ayush.tasktracker.dto;

import com.ayush.tasktracker.enums.TaskPriority;
import com.ayush.tasktracker.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
