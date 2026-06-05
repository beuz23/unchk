package com.unchk.controller;

import com.unchk.models.Formation;
import com.unchk.service.FormationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formations")
@CrossOrigin("*")
public class FormationController {

    private final FormationService
            formationService;

    public FormationController(
            FormationService formationService
    ) {

        this.formationService =
                formationService;

    }

    @GetMapping
    public List<Formation> getAll() {

        return formationService
                .getAll();

    }

    @PostMapping
    public Formation create(

            @RequestBody
            Formation formation

    ) {

        return formationService
                .create(
                        formation
                );

    }

    @PutMapping("/{id}")
    public Formation update(

            @PathVariable
            Long id,

            @RequestBody
            Formation formation

    ) {

        return formationService
                .update(
                        id,
                        formation
                );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        formationService
                .delete(id);

    }

}