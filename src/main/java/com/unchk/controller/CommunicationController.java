package com.unchk.controller;

import com.unchk.models.Communication;
import com.unchk.service.CommunicationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/communications")
@CrossOrigin("*")
public class CommunicationController {

    private final CommunicationService service;

    public CommunicationController(
            CommunicationService service
    ) {

        this.service = service;

    }

    @GetMapping
    public List<Communication> getAll() {

        return service.getAll();

    }

    @PostMapping
    public Communication create(

            @RequestBody
            Communication communication

    ) {

        return service.create(
                communication
        );

    }

    @PutMapping("/{id}")
    public Communication update(

            @PathVariable
            Long id,

            @RequestBody
            Communication communication

    ) {

        return service.update(
                id,
                communication
        );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        service.delete(
                id
        );

    }

}