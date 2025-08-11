package com.ayush.tasktracker.controller;

import com.ayush.tasktracker.dto.TaskListDto;
import com.ayush.tasktracker.entity.User;
import com.ayush.tasktracker.service.TaskListService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping(path = "/api/task-lists")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskListController {

    private final TaskListService service;

    @Autowired
    public TaskListController(TaskListService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<TaskListDto>> getAllList() {
        try {
            List<TaskListDto> allList = service.getAllList();
            return new ResponseEntity<>(allList, HttpStatus.OK);
        }
        catch (Exception e){

            log.error("Failed to fetch task lists: {}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskListDto> getTaskListById(@PathVariable UUID id){
        try {
            TaskListDto byId = service.getTaskListById(id);
            return new ResponseEntity<>(byId ,HttpStatus.OK);
        }
        catch (Exception e){
            log.error("element not present and the error is{}", String.valueOf(e));
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping()
    public ResponseEntity<TaskListDto> createTasklist(@RequestBody TaskListDto taskListDto ,
                                                      @RequestBody User user){
        try {
            TaskListDto createdTaskList = service.createTaskList(taskListDto , user);

            return new ResponseEntity<>(createdTaskList , HttpStatus.CREATED);
        }
        catch (Exception e) {
            log.error("Failed to create task list: {}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskListDto> updateTasklist(@PathVariable UUID id ,@RequestBody TaskListDto taskListDto){
        try{
            TaskListDto updated = service.updateTaskList(id, taskListDto);
            return new ResponseEntity<>(updated , HttpStatus.OK);
        }
        catch (Exception e){
            log.error("Failed to update task list: {}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTasklist(@PathVariable UUID id){
        try {
            service.deleteTaskList(id);
            return new ResponseEntity<>("Successfully deleted taskList" , HttpStatus.OK);
        }
        catch (Exception e) {
            log.error("TaskList is not deleted: {}" , e.getMessage() , e);
            return new ResponseEntity<>("TaskList id not matched or item not deleted" , HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
