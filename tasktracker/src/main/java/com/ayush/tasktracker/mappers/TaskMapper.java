package com.ayush.tasktracker.mappers;

import com.ayush.tasktracker.dto.TaskDto;
import com.ayush.tasktracker.entity.Tasks;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper{

    public Tasks convertToEntity(TaskDto taskDto) {
        return new Tasks(
                taskDto.id(),
                taskDto.title(),
                taskDto.description(),
                taskDto.dueDate(),
                taskDto.priority(),
                taskDto.status(),
                null,
                null,
                null
        );
    }

    public TaskDto convertToDto(Tasks tasks) {
        return new TaskDto(
                tasks.getId(),
                tasks.getTitle(),
                tasks.getDescription(),
                tasks.getDueDate(),
                tasks.getPriority(),
                tasks.getStatus()
        );
    }
}
