package com.unchk.service;

import com.unchk.models.Teacher;
import com.unchk.repository.TeacherRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherService(
            TeacherRepository teacherRepository
    ) {

        this.teacherRepository =
                teacherRepository;

    }

    public List<Teacher> getAll() {

        return teacherRepository.findAll();

    }

    public Teacher create(
            Teacher teacher
    ) {

        return teacherRepository.save(
                teacher
        );

    }

    public Teacher update(

            Long id,

            Teacher teacher

    ) {

        Teacher existing =
                teacherRepository
                        .findById(id)
                        .orElseThrow();

        existing.setFirstname(
                teacher.getFirstname()
        );

        existing.setLastname(
                teacher.getLastname()
        );

        existing.setEmail(
                teacher.getEmail()
        );

        existing.setPhone(
                teacher.getPhone()
        );

        existing.setSpecialite(
                teacher.getSpecialite()
        );

        existing.setTypeFormateur(
                teacher.getTypeFormateur()
        );

        return teacherRepository.save(
                existing
        );

    }

    public void delete(
            Long id
    ) {

        teacherRepository.deleteById(
                id
        );

    }

}