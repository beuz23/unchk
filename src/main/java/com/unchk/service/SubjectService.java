package com.unchk.service;

import com.unchk.models.Subject;
import com.unchk.repository.SubjectRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(
            SubjectRepository subjectRepository
    ) {
        this.subjectRepository = subjectRepository;
    }

    public List<Subject> getAll() {

        return subjectRepository.findAll();

    }

    public Subject create(
            Subject subject
    ) {

        return subjectRepository.save(
                subject
        );

    }

    public void delete(
            Long id
    ) {

        subjectRepository.deleteById(
                id
        );

    }

}