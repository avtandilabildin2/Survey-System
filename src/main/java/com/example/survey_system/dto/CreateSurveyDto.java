package com.example.survey_system.dto;

import java.util.List;

public class CreateSurveyDto {
    String title;
    String description;
    List<CreateQuestionDto> questions;
}
