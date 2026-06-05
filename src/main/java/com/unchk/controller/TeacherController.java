package com.unchk.controller;

import com.unchk.models.Teacher;
import com.unchk.service.TeacherService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin("*")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(
            TeacherService teacherService
    ) {

        this.teacherService =
                teacherService;

    }

    @GetMapping
    public List<Teacher> getAll() {

        return teacherService.getAll();

    }

    @PostMapping
    public Teacher create(

            @RequestBody
            Teacher teacher

    ) {

        return teacherService.create(
                teacher
        );

    }

    @PutMapping("/{id}")
    public Teacher update(

            @PathVariable
            Long id,

            @RequestBody
            Teacher teacher

    ) {

        return teacherService.update(
                id,
                teacher
        );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        teacherService.delete(
                id
        );

    }

}