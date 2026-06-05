package com.unchk.controller;

import com.unchk.models.Graduate;
import com.unchk.service.GraduateService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/graduates")
@CrossOrigin("*")
public class GraduateController {

    private final GraduateService graduateService;

    public GraduateController(
            GraduateService graduateService
    ) {

        this.graduateService =
                graduateService;

    }

    @GetMapping
    public List<Graduate> getAll() {

        return graduateService.getAll();

    }

    @PostMapping
    public Graduate create(

            @RequestBody
            Graduate graduate

    ) {

        return graduateService.create(
                graduate
        );

    }

    @PutMapping("/{id}")
    public Graduate update(

            @PathVariable
            Long id,

            @RequestBody
            Graduate graduate

    ) {

        return graduateService.update(
                id,
                graduate
        );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        graduateService.delete(
                id
        );

    }

}