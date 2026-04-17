package com.example.survey_system.service;

import com.example.survey_system.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto register(UserDto userDto);
    UserDto getById(Long id);
    List<UserDto> getAll();
}
