package com.example.survey_system.service.impl;

import com.example.survey_system.dto.AnswerDto;
import com.example.survey_system.entity.Answer;
import com.example.survey_system.mapper.AnswerMapper;
import com.example.survey_system.repository.AnswerRepository;
import com.example.survey_system.service.AnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnswerServiceImpl implements AnswerService {

    private final AnswerRepository answerRepository;

    @Override
    public AnswerDto create(AnswerDto dto, Long userId) {
        Answer answer = AnswerMapper.fromDto(dto, userId);
        Answer saved = answerRepository.save(answer);
        return AnswerMapper.toDto(saved);
    }

    @Override
    public List<AnswerDto> getAllByUser(Long userId) {
        return answerRepository.findAllByUserId(userId)
                .stream()
                .map(AnswerMapper::toDto)
                .toList();
    }
}
