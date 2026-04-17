package com.example.survey_system.controller;

import com.example.survey_system.dto.SurveyDto;
import com.example.survey_system.service.SurveyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/surveys")
@RequiredArgsConstructor
public class SurveyController {

    private final SurveyService surveyService;

    @PostMapping
    public SurveyDto create(@RequestBody SurveyDto dto) {
        return surveyService.create(dto);
    }

    @GetMapping
    public List<SurveyDto> getAll() {
        return surveyService.getAll();
    }

    @GetMapping("/{id}")
    public SurveyDto getById(@PathVariable Long id) {
        return surveyService.getById(id);
    }
}
