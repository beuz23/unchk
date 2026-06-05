package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "meetings")
public class Meeting {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String titre;

    private String typeReunion;

    private String dateReunion;

    private String heureReunion;

    private String lieu;

    @Column(length = 5000)
    private String description;

    public Meeting() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(
            String titre
    ) {
        this.titre = titre;
    }

    public String getTypeReunion() {
        return typeReunion;
    }

    public void setTypeReunion(
            String typeReunion
    ) {
        this.typeReunion =
                typeReunion;
    }

    public String getDateReunion() {
        return dateReunion;
    }

    public void setDateReunion(
            String dateReunion
    ) {
        this.dateReunion =
                dateReunion;
    }

    public String getHeureReunion() {
        return heureReunion;
    }

    public void setHeureReunion(
            String heureReunion
    ) {
        this.heureReunion =
                heureReunion;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(
            String lieu
    ) {
        this.lieu = lieu;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description
    ) {
        this.description =
                description;
    }

}