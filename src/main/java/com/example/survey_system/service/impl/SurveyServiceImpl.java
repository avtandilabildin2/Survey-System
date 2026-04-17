package com.example.survey_system.service.impl;

import com.example.survey_system.dto.SurveyDto;
import com.example.survey_system.entity.Question;
import com.example.survey_system.entity.Subject;
import com.example.survey_system.entity.Survey;
import com.example.survey_system.mapper.SurveyMapper;
import com.example.survey_system.repository.SurveyRepository;
import com.example.survey_system.service.SurveyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static com.example.survey_system.mapper.SurveyMapper.toDto;

@Service
@RequiredArgsConstructor
public class SurveyServiceImpl implements SurveyService {

    private final SurveyRepository surveyRepository;


    @Override
    public SurveyDto create(SurveyDto dto) {

        Survey survey = new Survey();
        survey.setTitle(dto.getTitle());
        survey.setDescription(dto.getDescription());
        survey.setActive(dto.isActive());
        survey.setDeadline(dto.getDeadline());

        if (dto.getQuestions() != null) {
            List<Question> questions = dto.getQuestions().stream().map(qdto -> {

                Question q = new Question();
                q.setText(qdto.getText());
                q.setType(qdto.getType());

                Subject subject = new Subject();
                subject.setId(qdto.getSubjectId());
                q.setSubject(subject);

                q.setSurvey(survey); // 🔥 КЛЮЧЕВО

                return q;
            }).toList();

            survey.setQuestions(questions);
        }

        Survey saved = surveyRepository.save(survey);

        return toDto(saved);
    }

    @Override
    public List<SurveyDto> getAll() {
        return surveyRepository.findAll()
                .stream()
                .map(SurveyMapper::toDto)
                .toList();
    }

    @Override
    public SurveyDto getById(Long id) {
        Survey survey = surveyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Survey not found"
                ));
        return toDto(survey);
    }
}
