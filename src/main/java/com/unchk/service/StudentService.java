package com.unchk.service;

import com.unchk.models.Student;
import com.unchk.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(
            StudentRepository studentRepository
    ) {
        this.studentRepository =
                studentRepository;
    }

    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    public Student createStudent(
            Student student
    ) {

        return studentRepository.save(
                student
        );
    }

    public Student update(
            Long id,
            Student student
    ) {

        Student existing =
                studentRepository
                        .findById(id)
                        .orElseThrow();

        existing.setFirstname(
                student.getFirstname()
        );

        existing.setLastname(
                student.getLastname()
        );

        existing.setEmail(
                student.getEmail()
        );
        existing.setIne(
        student.getIne()
);

existing.setBirthDate(
        student.getBirthDate()
);

existing.setFormation(
        student.getFormation()
);

existing.setPromo(
        student.getPromo()
);

existing.setStartYear(
        student.getStartYear()
);

existing.setEndYear(
        student.getEndYear()
);

existing.setDiplomas(
        student.getDiplomas()
);

existing.setOtherFormations(
        student.getOtherFormations()
);

        return studentRepository.save(
                existing
        );
    }

    public void deleteStudent(
            Long id
    ) {

        studentRepository.deleteById(
                id
        );
    }
}