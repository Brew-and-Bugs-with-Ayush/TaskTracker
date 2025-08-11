package com.ayush.tasktracker.service;

import com.ayush.tasktracker.dto.TaskDto;
import com.ayush.tasktracker.entity.TaskList;
import com.ayush.tasktracker.entity.Tasks;
import com.ayush.tasktracker.enums.TaskPriority;
import com.ayush.tasktracker.enums.TaskStatus;
import com.ayush.tasktracker.mappers.TaskMapper;
import com.ayush.tasktracker.repo.TaskListRepository;
import com.ayush.tasktracker.repo.TaskRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class TaskService {

    private final TaskMapper mapper;
    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    @Autowired
    public TaskService(TaskMapper mapper, TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.mapper = mapper;
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    public List<TaskDto> getAllTask(UUID taskListId){
        try {
            List<Tasks> byTaskListId = taskRepository.findByTaskListId(taskListId);

            return byTaskListId.stream()
                    .map(mapper::convertToDto)
                    .toList();
        }
        catch (Exception e){
            log.error("Failed to fetch tasks for TaskList ID {}: {}", taskListId, e.getMessage(), e);
            throw new IllegalStateException("Could not fetch tasks", e);
        }
    }

    public TaskDto getTask(UUID taskListID , UUID taskID){
        try {
            Tasks task = taskRepository.findByTaskListIdAndId(taskListID, taskID).orElseThrow(() ->
                    new NoSuchElementException("Task not found with given TaskList ID and Task ID"));

            return mapper.convertToDto(task);
        }
        catch (Exception e) {
            log.error("Could not fetch task for TaskList ID {} and Task ID {}: {}",
                    taskListID, taskID, e.getMessage(), e);
            throw new IllegalStateException("Could not fetch task", e);
        }
    }

    @Transactional
    public TaskDto createTasks(UUID taskListId , TaskDto taskDto){
        try{
            if (taskDto.title() == null || taskDto.title().isBlank()) {
                throw new IllegalArgumentException("Task title must be present");
            }
            TaskPriority priority = Optional.ofNullable(taskDto.priority())
                    .orElse(TaskPriority.MEDIUM);

            TaskStatus status = TaskStatus.OPEN;

            TaskList taskList = taskListRepository.findById(taskListId).orElseThrow(() ->
                    new NoSuchElementException("TaskList not found"));

            // Create entity
            Tasks task = new Tasks();
            task.setTitle(taskDto.title());
            task.setDescription(taskDto.description());
            task.setDueDate(taskDto.dueDate());
            task.setPriority(priority);
            task.setStatus(status);
            task.setTaskList(taskList);
            task.setCreatedDate(LocalDateTime.now());
            task.setUpdateDate(LocalDateTime.now());

            Tasks saveTask = taskRepository.save(task);

            return mapper.convertToDto(saveTask);
        }
        catch (Exception e){
            log.error("Failed to create task in TaskList {}: {}", taskListId, e.getMessage(), e);
            throw new IllegalStateException("Could not create task", e);
        }
    }

    @Transactional
    public TaskDto updateTask(UUID taskListID ,UUID taskId , TaskDto taskDto){
        if (taskDto.id() == null) {
            throw new IllegalArgumentException("Task must have an ID for update");
        }
        Tasks tasks = taskRepository.findById(taskId).orElseThrow(() ->
                new IllegalArgumentException("Task list not found" + taskId));

        tasks.setTitle(taskDto.title());
        tasks.setDescription(taskDto.description());
        tasks.setDueDate(taskDto.dueDate());
        tasks.setPriority(taskDto.priority());
        tasks.setStatus(taskDto.status());
        tasks.setUpdateDate(LocalDateTime.now());

        Tasks save = taskRepository.save(tasks);

        return mapper.convertToDto(save);
    }

    public void deleteTask(UUID taskListId, UUID taskId) {
        try {
            taskRepository.findById(taskId).orElseThrow(() ->
                    new NoSuchElementException("TaskList not found with ID: " + taskId));
            taskRepository.deleteById(taskId);

            log.info("Deleted Task with ID: {}", taskId);
        }
        catch (Exception e) {
            log.error("Failed to delete Task with ID {}: {}", taskId, e.getMessage(), e);
            throw new IllegalStateException("Could not delete task ", e);
        }
    }
}
