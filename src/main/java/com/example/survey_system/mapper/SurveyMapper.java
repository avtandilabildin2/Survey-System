package com.example.survey_system.mapper;

import com.example.survey_system.dto.AnswerDto;
import com.example.survey_system.dto.SurveyDto;
import com.example.survey_system.entity.Answer;
import com.example.survey_system.entity.Survey;

public class SurveyMapper {
    public static SurveyDto toDto(Survey s) {
        SurveyDto dto = new SurveyDto();
        dto.setTitle(s.getTitle());
        dto.setDescription(s.getDescription());
        dto.setActive(s.isActive());
        dto.setDeadline(s.getDeadline());

        return dto;
    }

    public static Survey fromDto(SurveyDto dto) {
        Survey s = new Survey();
        s.setTitle(dto.getTitle());
        s.setDescription(dto.getDescription());
        s.setActive(dto.isActive());
        s.setDeadline(dto.getDeadline());
        return s;
    }
}

