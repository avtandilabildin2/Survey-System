package com.example.survey_system.mapper;

import com.example.survey_system.dto.UserDto;
import com.example.survey_system.entity.Role;
import com.example.survey_system.entity.UserEntity;

public class UserMapper {

    public static UserDto toDto(UserEntity user) {
        UserDto dto = new UserDto();
        dto.setPassword(user.getPassword());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }

    public static UserEntity fromDto(UserDto dto) {
        UserEntity user = new UserEntity();
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        return user;
    }
}
