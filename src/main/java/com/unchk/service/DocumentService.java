package com.unchk.service;

import com.unchk.models.Document;
import com.unchk.repository.DocumentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository
            documentRepository;

    public DocumentService(
            DocumentRepository documentRepository
    ) {

        this.documentRepository =
                documentRepository;

    }

    public List<Document> getAll() {

        return documentRepository
                .findAll();

    }

    public Document create(
            Document document
    ) {

        return documentRepository
                .save(
                        document
                );

    }

    public Document update(

            Long id,

            Document document

    ) {

        Document existing =
                documentRepository
                        .findById(id)
                        .orElseThrow();

        existing.setTitle(
                document.getTitle()
        );

        existing.setType(
                document.getType()
        );

        existing.setFileName(
                document.getFileName()
        );

        existing.setDateDocument(
                document.getDateDocument()
        );

        existing.setDescription(
                document.getDescription()
        );

        existing.setSender(
                document.getSender()
        );

        existing.setConfidentialityLevel(
                document.getConfidentialityLevel()
        );

        return documentRepository
                .save(
                        existing
                );

    }

    public void delete(
            Long id
    ) {

        documentRepository
                .deleteById(id);

    }

}