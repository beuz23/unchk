package com.unchk.service;

import com.unchk.models.Graduate;
import com.unchk.repository.GraduateRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GraduateService {

    private final GraduateRepository graduateRepository;

    public GraduateService(
            GraduateRepository graduateRepository
    ) {

        this.graduateRepository =
                graduateRepository;

    }

    public List<Graduate> getAll() {

        return graduateRepository.findAll();

    }

    public Graduate create(
            Graduate graduate
    ) {

        return graduateRepository.save(
                graduate
        );

    }

    public Graduate update(

            Long id,

            Graduate graduate

    ) {

        Graduate existing =
                graduateRepository
                        .findById(id)
                        .orElseThrow();

        existing.setStudentName(
                graduate.getStudentName()
        );

        existing.setGraduationYear(
                graduate.getGraduationYear()
        );

        existing.setEmploymentType(
                graduate.getEmploymentType()
        );

        existing.setCompanyName(
                graduate.getCompanyName()
        );

        existing.setPosition(
                graduate.getPosition()
        );

        existing.setSector(
                graduate.getSector()
        );

        existing.setEmploymentDate(
                graduate.getEmploymentDate()
        );

        existing.setStatus(
                graduate.getStatus()
        );

        return graduateRepository.save(
                existing
        );

    }

    public void delete(
            Long id
    ) {

        graduateRepository.deleteById(
                id
        );

    }

}