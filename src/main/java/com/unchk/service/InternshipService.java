package com.unchk.service;

import com.unchk.models.Internship;
import com.unchk.repository.InternshipRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternshipService {

    private final InternshipRepository internshipRepository;

    public InternshipService(
            InternshipRepository internshipRepository
    ) {

        this.internshipRepository =
                internshipRepository;

    }

    public List<Internship> getAll() {

        return internshipRepository.findAll();

    }

    public Internship create(
            Internship internship
    ) {

        return internshipRepository.save(
                internship
        );

    }

    public Internship update(

            Long id,

            Internship internship

    ) {

        Internship existing =
                internshipRepository
                        .findById(id)
                        .orElseThrow();

        existing.setStudentName(
                internship.getStudentName()
        );

        existing.setPartnerName(
                internship.getPartnerName()
        );

        existing.setTutorName(
                internship.getTutorName()
        );

        existing.setStartDate(
                internship.getStartDate()
        );

        existing.setEndDate(
                internship.getEndDate()
        );

        existing.setStatus(
                internship.getStatus()
        );

        existing.setContactPhone(
                internship.getContactPhone()
        );

        existing.setContactEmail(
                internship.getContactEmail()
        );

        existing.setInternshipReport(
                internship.getInternshipReport()
        );

        existing.setInsertionType(
                internship.getInsertionType()
        );

        existing.setEmployerName(
                internship.getEmployerName()
        );

        return internshipRepository.save(
                existing
        );

    }

    public void delete(
            Long id
    ) {

        internshipRepository.deleteById(
                id
        );

    }

}