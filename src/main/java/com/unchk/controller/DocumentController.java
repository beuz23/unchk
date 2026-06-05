package com.unchk.controller;

import com.unchk.models.Document;
import com.unchk.service.DocumentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin("*")
public class DocumentController {

    private final DocumentService
            documentService;

    public DocumentController(
            DocumentService documentService
    ) {

        this.documentService =
                documentService;

    }

    @GetMapping
    public List<Document> getAll() {

        return documentService
                .getAll();

    }

    @PostMapping
    public Document create(

            @RequestBody
            Document document

    ) {

        return documentService
                .create(
                        document
                );

    }

    @PutMapping("/{id}")
    public Document update(

            @PathVariable
            Long id,

            @RequestBody
            Document document

    ) {

        return documentService
                .update(
                        id,
                        document
                );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        documentService
                .delete(
                        id
                );

    }

}