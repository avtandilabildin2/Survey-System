package com.example.survey_system.service;

import com.example.survey_system.dto.AnswerDto;

import java.util.List;

public interface AnswerService {
    AnswerDto create(AnswerDto dto, Long userId);
    List<AnswerDto> getAllByUser(Long userId);
}
