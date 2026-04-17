package com.example.survey_system.dto;

import lombok.Data;

@Data
public class SurveyResultDto {
   private Long surveyId;
   private int totalResponses;
   private Double averageRating;
}
