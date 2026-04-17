package com.example.survey_system.dto;

import lombok.Data;

@Data
public class AnswerDto {
    private Long questionId;
    private String value;
}
