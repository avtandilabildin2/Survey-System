package com.example.survey_system.dto;

import lombok.Data;

import java.util.List;
@Data
public class SurveyDto {

   private String title;
   private String description;
   private boolean active;
   private String deadline;
   private List<QuestionDto> questions;
}
