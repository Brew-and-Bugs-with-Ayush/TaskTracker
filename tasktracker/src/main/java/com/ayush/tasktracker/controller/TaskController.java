package com.ayush.tasktracker.controller;

import com.ayush.tasktracker.dto.TaskDto;
import com.ayush.tasktracker.service.TaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/task-lists/{taskListID}/tasks")
@CrossOrigin(origins = "http://localhost:5173")
@Slf4j
public class TaskController {

    private final TaskService service;

    @Autowired
    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<TaskDto>> getAllTask(@PathVariable UUID taskListID){
        try {
            List<TaskDto> allTask = service.getAllTask(taskListID);
            return new ResponseEntity<>(allTask, HttpStatus.OK);
        }
        catch (Exception e){
            log.error("Failed to fetch tasks: {}" , e.getMessage() , e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{taskID}")
    public ResponseEntity<TaskDto> getTask(@PathVariable UUID taskListID ,
                                           @PathVariable UUID taskID){
        try {
            TaskDto task = service.getTask(taskListID, taskID);
            return new ResponseEntity<>(task, HttpStatus.OK);
        }
        catch (Exception e) {
            log.error("Could not fetch task for TaskList ID {} and Task ID {}: {}",
                    taskListID, taskID, e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping()
    public ResponseEntity<TaskDto> createTasks(@PathVariable UUID taskListID ,@RequestBody TaskDto taskDto){
        try {
            TaskDto tasks = service.createTasks(taskListID, taskDto);

            return new ResponseEntity<>(tasks , HttpStatus.CREATED);
        }
        catch (Exception e){
            log.error("Failed to create task in TaskList {}: {}", taskListID, e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskDto> updateTask(
            @PathVariable UUID taskListID,
            @PathVariable UUID taskId ,
            @RequestBody TaskDto taskDto){
        try {
            TaskDto dto = service.updateTask(taskListID , taskId , taskDto);

            return new ResponseEntity<>(dto , HttpStatus.OK);
        }
        catch (Exception e){
            log.error("Failed to update the task{}: {}" , taskId , e.getMessage() , e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(
            @PathVariable UUID taskListID,
            @PathVariable UUID taskId
    ){
        try {
            service.deleteTask(taskListID , taskId);

            return new ResponseEntity<>("Successfully deleted task" , HttpStatus.OK);
        }
        catch (Exception e){
            log.error("Task is not deleted: {}" , e.getMessage() , e);
            return new ResponseEntity<>("Task id not matched or Task not deleted" , HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
