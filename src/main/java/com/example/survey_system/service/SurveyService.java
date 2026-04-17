package com.example.survey_system.service;

import com.example.survey_system.dto.SurveyDto;

import java.util.List;

public interface SurveyService {
    SurveyDto create(SurveyDto dto);
    List<SurveyDto> getAll();
    SurveyDto getById(Long id);
}
