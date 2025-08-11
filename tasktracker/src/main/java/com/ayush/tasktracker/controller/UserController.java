package com.ayush.tasktracker.controller;

import com.ayush.tasktracker.dto.UserDto;
import com.ayush.tasktracker.entity.User;
import com.ayush.tasktracker.repo.UserRepository;
import com.ayush.tasktracker.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@Slf4j
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;
    private final PasswordEncoder encoder;
    private final UserRepository repo;


    @Autowired
    public UserController(UserService service, PasswordEncoder encoder, UserRepository repo) {
        this.service = service;
        this.encoder = encoder;
        this.repo = repo;
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> getAllUsers() {
        try {
            List<UserDto> allUsers = service.getAllUsers();

            return new ResponseEntity<>(allUsers, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Failed to fetch Users: {}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable UUID id) {
        try {
            UserDto userById = service.getUserById(id);

            return new ResponseEntity<>(userById, HttpStatus.OK);
        } catch (Exception e) {
            log.error("User not present and the error is{}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping()
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto dto) {
        try {
            UserDto user = service.createUser(dto);

            return new ResponseEntity<>(user, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Failed to create User: {}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable UUID id, @RequestBody UserDto dto) {
        try {
            UserDto updatedUser = service.updateUser(id, dto);

            return updatedUser != null ? new ResponseEntity<>(updatedUser, HttpStatus.OK) :
                    new ResponseEntity<>(HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            log.error("Failed to update User: {}", e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable UUID id) {
        try {
            service.deleteUser(id);

            return new ResponseEntity<>("Successfully deleted ", HttpStatus.OK);

        } catch (Exception e) {
            log.error("User is not deleted: {}", e.getMessage(), e);
            return new ResponseEntity<>("User not deleted", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}