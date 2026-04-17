package com.example.survey_system.service.impl;

import com.example.survey_system.dto.QuestionDto;
import com.example.survey_system.dto.SurveyDto;
import com.example.survey_system.entity.Question;
import com.example.survey_system.entity.Survey;
import com.example.survey_system.mapper.QuestionMapper;
import com.example.survey_system.repository.QuestionRepository;
import com.example.survey_system.repository.SurveyRepository;
import com.example.survey_system.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final SurveyRepository surveyRepository;
    @Override
    public QuestionDto create(QuestionDto dto, Long surveyId) {

        Survey survey = surveyRepository.findById(surveyId)
                .orElseThrow(() -> new RuntimeException("Survey not found"));

        Question question = QuestionMapper.fromDto(dto, survey);

        Question saved = questionRepository.save(question);

        return QuestionMapper.toDto(saved);
    }

    @Override
    public List<QuestionDto> getAll() {
        return questionRepository.findAll()
                .stream()
                .map(QuestionMapper::toDto)
                .toList();
    }

    @Override
    public QuestionDto getById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Question not found"
                ));

        return QuestionMapper.toDto(question);
    }
}
