package com.unchk.controller;

import com.unchk.models.Grade;
import com.unchk.repository.GradeRepository;
import com.unchk.service.GradeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@CrossOrigin("*")
public class GradeController {

    private final GradeService gradeService;

    private final GradeRepository gradeRepository;

    public GradeController(
            GradeService gradeService,
            GradeRepository gradeRepository
    ) {

        this.gradeService =
                gradeService;

        this.gradeRepository =
                gradeRepository;
    }

    @GetMapping
    public List<Grade> getAll() {

        return gradeService.getAll();

    }

    @PostMapping
    public Grade create(
            @RequestBody Grade grade
    ) {

        return gradeService.create(
                grade
        );

    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {

        gradeService.delete(id);

    }

    @GetMapping("/average/{studentName}")
    public Double getAverage(
            @PathVariable String studentName
    ) {

        Double average =
                gradeRepository
                        .getAverageByStudent(
                                studentName
                        );

        return average == null
                ? 0.0
                : average;
    }

    @GetMapping("/ranking")
    public List<Object[]> getRanking() {

        return gradeRepository
                .getRanking();

    }

}