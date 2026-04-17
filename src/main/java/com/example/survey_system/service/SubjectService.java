package com.example.survey_system.service;

import com.example.survey_system.dto.SubjectDto;

import java.util.List;

public interface SubjectService {
    SubjectDto create(SubjectDto dto);
    List<SubjectDto> getAll();
    SubjectDto getById(Long id);
}
