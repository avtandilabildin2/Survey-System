package com.example.survey_system.controller;

import com.example.survey_system.dto.SubjectDto;
import com.example.survey_system.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @PostMapping
    public SubjectDto create(@RequestBody SubjectDto dto) {
        return subjectService.create(dto);
    }

    @GetMapping
    public List<SubjectDto> getAll() {
        return subjectService.getAll();
    }

    @GetMapping("/{id}")
    public SubjectDto getById(@PathVariable Long id) {
        return subjectService.getById(id);
    }
}
