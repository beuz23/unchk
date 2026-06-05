package com.unchk.controller;

import com.unchk.repository.StudentRepository;
import com.unchk.repository.FormationRepository;
import com.unchk.repository.TeacherRepository;
import com.unchk.repository.InternshipRepository;
import com.unchk.repository.PartnerRepository;
import com.unchk.repository.GraduateRepository;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final StudentRepository studentRepository;

    private final FormationRepository formationRepository;

    private final TeacherRepository teacherRepository;

    private final InternshipRepository internshipRepository;

    private final PartnerRepository partnerRepository;

    private final GraduateRepository graduateRepository;

    public DashboardController(

            StudentRepository studentRepository,

            FormationRepository formationRepository,

            TeacherRepository teacherRepository,

            InternshipRepository internshipRepository,

            PartnerRepository partnerRepository,

            GraduateRepository graduateRepository

    ) {

        this.studentRepository =
                studentRepository;

        this.formationRepository =
                formationRepository;

        this.teacherRepository =
                teacherRepository;

        this.internshipRepository =
                internshipRepository;

        this.partnerRepository =
                partnerRepository;

        this.graduateRepository =
                graduateRepository;

    }

    @GetMapping("/stats")
    public Map<String, Long> stats() {

        Map<String, Long> stats =
                new HashMap<>();

        stats.put(
                "students",
                studentRepository.count()
        );

        stats.put(
                "formations",
                formationRepository.count()
        );

        stats.put(
                "teachers",
                teacherRepository.count()
        );

        stats.put(
                "internships",
                internshipRepository.count()
        );

        stats.put(
                "partners",
                partnerRepository.count()
        );

        stats.put(
                "graduates",
                graduateRepository.count()
        );

        return stats;

    }

}