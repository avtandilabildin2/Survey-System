package com.example.survey_system.service.impl;

import com.example.survey_system.dto.SubjectDto;
import com.example.survey_system.entity.Subject;
import com.example.survey_system.mapper.SubjectMapper;
import com.example.survey_system.repository.SubjectRepository;
import com.example.survey_system.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;

    @Override
    public SubjectDto create(SubjectDto dto) {
        Subject subject = subjectMapper.fromDto(dto);
        Subject saved = subjectRepository.save(subject);
        return SubjectMapper.toDto(saved);
    }

    @Override
    public List<SubjectDto> getAll() {
        return subjectRepository.findAll()
                .stream()
                .map(SubjectMapper::toDto)
                .toList();
    }

    @Override
    public SubjectDto getById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Subject not found"
                ));

        return SubjectMapper.toDto(subject);
    }
}
