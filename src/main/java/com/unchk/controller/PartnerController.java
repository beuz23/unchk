package com.unchk.controller;

import com.unchk.models.Partner;
import com.unchk.service.PartnerService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
@CrossOrigin("*")
public class PartnerController {

    private final PartnerService partnerService;

    public PartnerController(
            PartnerService partnerService
    ) {

        this.partnerService =
                partnerService;

    }

    @GetMapping
    public List<Partner> getAll() {

        return partnerService.getAll();

    }

    @PostMapping
    public Partner create(

            @RequestBody
            Partner partner

    ) {

        return partnerService.create(
                partner
        );

    }

    @PutMapping("/{id}")
    public Partner update(

            @PathVariable
            Long id,

            @RequestBody
            Partner partner

    ) {

        return partnerService.update(
                id,
                partner
        );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        partnerService.delete(
                id
        );

    }

}