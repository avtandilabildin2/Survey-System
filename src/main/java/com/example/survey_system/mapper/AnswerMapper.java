package com.example.survey_system.mapper;

import com.example.survey_system.dto.AnswerDto;
import com.example.survey_system.entity.Answer;



public class AnswerMapper {

    public static AnswerDto toDto(Answer answer) {
        AnswerDto dto = new AnswerDto();
        dto.setQuestionId((long) answer.getQuestionId()); // если dto использует Long
        dto.setValue(answer.getValue());
        return dto;
    }


    public static Answer fromDto(AnswerDto dto, Long userId) {
        Answer answer = new Answer();
        answer.setQuestionId(dto.getQuestionId().intValue()); // у entity int
        answer.setUserId(userId);
        answer.setValue(dto.getValue());
        return answer;
    }
}