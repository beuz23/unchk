package com.unchk.controller;

import com.unchk.models.Student;
import com.unchk.service.StudentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin("*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(
            StudentService studentService
    ) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getAll() {

        return studentService.getAllStudents();
    }

    @PostMapping
    public Student create(
            @RequestBody Student student
    ) {

        return studentService.createStudent(
                student
        );
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        return studentService.update(
                id,
                student
        );
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {

        studentService.deleteStudent(
                id
        );
    }
}