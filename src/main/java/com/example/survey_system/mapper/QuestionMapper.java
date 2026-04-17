package com.example.survey_system.mapper;

import com.example.survey_system.dto.CreateQuestionDto;
import com.example.survey_system.dto.QuestionDto;
import com.example.survey_system.dto.SurveyDto;
import com.example.survey_system.entity.Question;
import com.example.survey_system.entity.Subject;
import com.example.survey_system.entity.Survey;


public class QuestionMapper {

    public static QuestionDto toDto(Question question) {

        QuestionDto dto = new QuestionDto();

        dto.setText(question.getText());
        dto.setType(question.getType());

        if (question.getSubject() != null) {
            dto.setSubjectId(question.getSubject().getId());
        }

        return dto;
    }

    public static Question fromCreateDto(CreateQuestionDto dto) {
        Question question = new Question();
        question.setText(dto.getText());
        question.setType(dto.getType());
        return question;
    }
    public static Question fromDto(QuestionDto dto, Survey survey) {

        Question question = new Question();

        question.setText(dto.getText());
        question.setType(dto.getType().toUpperCase());

        if (dto.getSubjectId() != null) {
            Subject subject = new Subject();
            subject.setId(dto.getSubjectId());
            question.setSubject(subject);
        }

        question.setSurvey(survey); // 🔥 ENTITY, НЕ DTO

        return question;
    }
}
