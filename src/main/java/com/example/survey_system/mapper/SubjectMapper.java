package com.example.survey_system.mapper;

import com.example.survey_system.dto.SubjectDto;
import com.example.survey_system.entity.Subject;
import org.springframework.stereotype.Component;

@Component
public class SubjectMapper {

    public static SubjectDto toDto(Subject subject) {
        SubjectDto dto = new SubjectDto();

        dto.setName(subject.getName());
        dto.setInstructorId(subject.getInstructorId()); // просто id
        return dto;
    }
    public static  Subject fromDto(SubjectDto dto) {
        Subject subject = new Subject();

        subject.setName(dto.getName());
        subject.setInstructorId(dto.getInstructorId());
        return subject;
    }
}
