package com.example.survey_system.controller;

import com.example.survey_system.dto.AnswerDto;
import com.example.survey_system.service.AnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/answers")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerService answerService;

    @PostMapping
    public AnswerDto create(@RequestBody AnswerDto dto, @RequestParam Long userId) {
        return answerService.create(dto, userId);
    }

    @GetMapping("/user/{userId}")
    public List<AnswerDto> getAllByUser(@PathVariable Long userId) {
        return answerService.getAllByUser(userId);
    }
}
