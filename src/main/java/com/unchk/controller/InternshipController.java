package com.unchk.controller;

import com.unchk.models.Internship;
import com.unchk.service.InternshipService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internships")
@CrossOrigin("*")
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(
            InternshipService internshipService
    ) {

        this.internshipService =
                internshipService;

    }

    @GetMapping
    public List<Internship> getAll() {

        return internshipService.getAll();

    }

    @PostMapping
    public Internship create(

            @RequestBody
            Internship internship

    ) {

        return internshipService.create(
                internship
        );

    }

    @PutMapping("/{id}")
    public Internship update(

            @PathVariable
            Long id,

            @RequestBody
            Internship internship

    ) {

        return internshipService.update(
                id,
                internship
        );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        internshipService.delete(
                id
        );

    }

}