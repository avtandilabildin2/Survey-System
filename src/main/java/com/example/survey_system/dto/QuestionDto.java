package com.example.survey_system.dto;

import lombok.Data;

@Data
public class QuestionDto {

    private String text;
    private String type;

    private Long subjectId; // можно оставить

}
