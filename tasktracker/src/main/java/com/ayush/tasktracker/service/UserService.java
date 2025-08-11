package com.ayush.tasktracker.service;

import com.ayush.tasktracker.dto.UserDto;
import com.ayush.tasktracker.entity.User;
import com.ayush.tasktracker.mappers.UserMapper;
import com.ayush.tasktracker.repo.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Slf4j
@Service
public class UserService {

    private final UserRepository repo;
    private final UserMapper mapper;
    private final PasswordEncoder encoder;
    private final EmailService emailService;

    @Autowired
    public UserService(UserRepository repo, UserMapper mapper, PasswordEncoder encoder, EmailService emailService) {
        this.repo = repo;
        this.mapper = mapper;
        this.encoder = encoder;
        this.emailService = emailService;
    }

    public List<UserDto> getAllUsers() {
        try {
            return repo.findAll()
                    .stream()
                    .map(mapper::convertToDto)
                    .toList();
        } catch (Exception e) {
            log.error("Failed to fetch users: {}", e.getMessage(), e);
            throw new IllegalArgumentException("Failed to fetch users sorry");
        }
    }

    public UserDto getUserById(UUID id) {
        try {
            User user = repo.findById(id).orElseThrow(() ->
                    new NoSuchElementException("User ID not found"));

            return mapper.convertToDto(user);
        } catch (Exception e) {
            log.error("Could  not fetch the user by id{}: {}", id, e.getMessage(), e);
            throw new IllegalStateException("Could not fetch User", e);
        }
    }

    @Transactional
    public UserDto createUser(UserDto dto){
        try {
            User user = mapper.convertToEntity(dto);
            user.setPassword(encoder.encode(dto.password()));


            User save = repo.save(user);
            return mapper.toDtoWithMessage(save , "User created Successfully");
        }
        catch (Exception e){
            log.error("User not created{}", e.getMessage(), e);
            throw new IllegalStateException("Failed to create User", e);
        }
    }

    @Transactional
    public User createUserFromOAuth(String email, String username) {
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setEmail(email);
        user.setUsername(username);
        // Use a dummy password (random UUID encoded)
        user.setPassword(encoder.encode(UUID.randomUUID().toString()));

        User savedUser = repo.save(user);
        try {
            emailService.sendLoginEmail(email, username);
        } catch (Exception e) {
            log.error("Failed to send login email to {}: {}", email, e.getMessage());
        }
        return savedUser;
    }

    @Transactional
    public UserDto updateUser(UUID id , UserDto dto){
        try {
            return repo.findById(id)
                    .map(existing -> {
                        existing.setUsername(dto.username());
                        existing.setEmail(dto.email());

                        User save = repo.save(existing);

                        return mapper.toDtoWithMessage(save , "User Updated Successfully");
                    }).orElse(null);
        }
        catch (Exception e){
            log.error("User not Updated{}", e.getMessage(), e);
            throw new IllegalStateException("Failed to update User", e);
        }
    }

    @Transactional
    public void deleteUser(UUID id){
        try {
            User user = repo.findById(id).orElseThrow(() ->
                    new NoSuchElementException("User not found incorrect id"));

            repo.delete(user);

            log.info("Deleted User with ID: {}", id);
        }
        catch (Exception e){
            log.error("Failed to delete User with ID {}: {}", id, e.getMessage(), e);
            throw new IllegalStateException("Could not delete User", e);
        }
    }
}
