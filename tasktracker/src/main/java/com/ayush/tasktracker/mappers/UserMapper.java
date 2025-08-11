package com.ayush.tasktracker.mappers;

import com.ayush.tasktracker.dto.UserDto;
import com.ayush.tasktracker.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public  User convertToEntity(UserDto userDto){
        User user = new User();

        user.setUsername(userDto.username());
        user.setEmail(userDto.email());

        return user;
    }

    public UserDto convertToDto(User user){
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                null
        );
    }

    public  UserDto toDtoWithMessage(User user, String message) {
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                message);
    }
}
