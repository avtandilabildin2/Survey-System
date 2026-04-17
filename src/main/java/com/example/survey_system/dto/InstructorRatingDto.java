package com.example.survey_system.dto;

import lombok.Data;

@Data
public class InstructorRatingDto {
   private Long instructorId;
   private String instructorName;
   private Double averageScore;
}
