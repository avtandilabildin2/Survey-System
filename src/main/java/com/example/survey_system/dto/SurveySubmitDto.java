package com.example.survey_system.dto;

import lombok.Data;

import java.util.List;
@Data
public class SurveySubmitDto {
    private Long surveyId;
    private List<AnswerDto> answers;
}
