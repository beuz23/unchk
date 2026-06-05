package com.unchk.service;

import com.unchk.models.Grade;
import com.unchk.repository.GradeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;

    public GradeService(
            GradeRepository gradeRepository
    ) {
        this.gradeRepository = gradeRepository;
    }

    public List<Grade> getAll() {
        return gradeRepository.findAll();
    }

    public Grade create(
            Grade grade
    ) {
        return gradeRepository.save(grade);
    }

    public void delete(
            Long id
    ) {
        gradeRepository.deleteById(id);
    }
}