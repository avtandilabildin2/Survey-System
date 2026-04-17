package com.example.survey_system.mapper;

import com.example.survey_system.dto.InstructorDto;
import com.example.survey_system.entity.Instructor;

public class InstructorMapper {

    public static InstructorDto toDto(Instructor instructor) {
        InstructorDto dto = new InstructorDto();
        dto.setId(instructor.getId());
        dto.setName(instructor.getName());
        dto.setDepartment(instructor.getDepartment());
        return dto;
    }
}