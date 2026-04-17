package com.example.survey_system.service;

import com.example.survey_system.dto.QuestionDto;
import com.example.survey_system.dto.SurveyDto;
import com.example.survey_system.entity.Survey;

import java.util.List;

public interface QuestionService {
    QuestionDto create(QuestionDto dto, Long surveyDto);
    List<QuestionDto> getAll();
    QuestionDto getById(Long id);
}
