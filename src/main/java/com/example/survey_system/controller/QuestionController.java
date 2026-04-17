package com.example.survey_system.controller;

import com.example.survey_system.dto.QuestionDto;
import com.example.survey_system.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping
    public QuestionDto create(@RequestBody QuestionDto dto,Long id) {
        return questionService.create(dto,id);
    }

    @GetMapping
    public List<QuestionDto> getAll() {
        return questionService.getAll();
    }

    @GetMapping("/{id}")
    public QuestionDto getById(@PathVariable Long id) {
        return questionService.getById(id);
    }
}
