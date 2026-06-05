package com.unchk.controller;

import com.unchk.models.Subject;
import com.unchk.service.SubjectService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin("*")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(
            SubjectService subjectService
    ) {
        this.subjectService = subjectService;
    }

    @GetMapping
    public List<Subject> getAll() {
        return subjectService.getAll();
    }

    @PostMapping
    public Subject create(
            @RequestBody Subject subject
    ) {
        return subjectService.create(subject);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {
        subjectService.delete(id);
    }
}