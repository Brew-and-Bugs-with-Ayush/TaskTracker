package com.ayush.tasktracker.service;

import com.ayush.tasktracker.dto.TaskListDto;
import com.ayush.tasktracker.entity.TaskList;
import com.ayush.tasktracker.entity.User;
import com.ayush.tasktracker.mappers.TaskListMapper;
import com.ayush.tasktracker.repo.TaskListRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Slf4j
public class TaskListService {

    private final TaskListRepository repo;
    private final TaskListMapper mapper;

    @Autowired
    public TaskListService(TaskListRepository repo, TaskListMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public List<TaskListDto> getAllList() {
        try {
            return repo.findAll()
                    .stream()
                    .map(mapper::convertToDto)
                    .toList();
        }
        catch (Exception e) {
            log.error("element not found{}", String.valueOf(e));
            return Collections.emptyList();
        }
    }

    public TaskListDto getTaskListById(UUID id) {
        try {
            TaskList taskList = repo.findById(id)
                    .orElseThrow(() -> new NoSuchElementException("TaskList not found with ID: " + id));

            return mapper.convertToDto(taskList);
        }
        catch (Exception e) {
            log.error("Failed to fetch task list by ID {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @Transactional
    public TaskListDto createTaskList(TaskListDto taskListDto , User user) {
        try {
            if (taskListDto.title() == null || taskListDto.title().isBlank()) {
                throw new IllegalArgumentException("Task list title must be present");
            }
            // Convert DTO to Entity
            TaskList taskListEntity = mapper.convertToEntity(taskListDto , user);

            // Set timestamps
            taskListEntity.setCreatedDate(LocalDateTime.now());
            taskListEntity.setUpdatedDate(LocalDateTime.now());

            // Save entity
            TaskList savedTaskList = repo.save(taskListEntity);

            // Convert back to DTO
            return mapper.convertToDto(savedTaskList);
        }
        catch (Exception e) {
            log.error("TaskList not created{}", e.getMessage(), e);
            throw new IllegalStateException("Failed to create TaskList", e);
        }
    }

    @Transactional
    public TaskListDto updateTaskList(UUID id, TaskListDto taskListDto) {
        try {
            if (taskListDto.id() == null) {
                throw new IllegalArgumentException("Task list must have an ID for update");
            }

            TaskList existingTaskList = repo.findById(id).orElseThrow(() ->
                    new IllegalArgumentException("Task list not found" + id));

            existingTaskList.setTitle(taskListDto.title());
            existingTaskList.setDescription(taskListDto.description());
            existingTaskList.setUpdatedDate(LocalDateTime.now());

            TaskList save = repo.save(existingTaskList);

            return mapper.convertToDto(save);
        }
        catch (Exception e) {
            log.error("TaskList not updated{}", e.getMessage(), e);
            throw new IllegalStateException("Failed to update TaskList", e);
        }
    }

    @Transactional
    public void deleteTaskList(UUID id) {
        try {
            TaskList taskList = repo.findById(id).orElseThrow(() ->
                    new NoSuchElementException("TaskList not found with ID: " + id));

            repo.delete(taskList);

            log.info("Deleted TaskList with ID: {}", id);
        }
        catch (Exception e) {
            log.error("Failed to delete TaskList with ID {}: {}", id, e.getMessage(), e);
            throw new IllegalStateException("Could not delete task list", e);
        }
    }

}
