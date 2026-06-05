package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String title;

    private String type;

    private String fileName;

    private String dateDocument;

    @Column(length = 5000)
    private String description;

    private String sender;

    private String confidentialityLevel;

    public Document() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(
            String title
    ) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(
            String type
    ) {
        this.type = type;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(
            String fileName
    ) {
        this.fileName = fileName;
    }

    public String getDateDocument() {
        return dateDocument;
    }

    public void setDateDocument(
            String dateDocument
    ) {
        this.dateDocument = dateDocument;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description
    ) {
        this.description = description;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(
            String sender
    ) {
        this.sender = sender;
    }

    public String getConfidentialityLevel() {
        return confidentialityLevel;
    }

    public void setConfidentialityLevel(
            String confidentialityLevel
    ) {
        this.confidentialityLevel =
                confidentialityLevel;
    }

}