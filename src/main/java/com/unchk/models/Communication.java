package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "communications")
public class Communication {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String title;

    private String type;

    private String dateEvent;

    @Column(length = 5000)
    private String description;

    private String author;

    private String roleAccess;

    private String documentPath;

    public Communication() {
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

    public String getDateEvent() {
        return dateEvent;
    }

    public void setDateEvent(
            String dateEvent
    ) {
        this.dateEvent = dateEvent;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description
    ) {
        this.description = description;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(
            String author
    ) {
        this.author = author;
    }

    public String getRoleAccess() {
        return roleAccess;
    }

    public void setRoleAccess(
            String roleAccess
    ) {
        this.roleAccess = roleAccess;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(
            String documentPath
    ) {
        this.documentPath =
                documentPath;
    }

}