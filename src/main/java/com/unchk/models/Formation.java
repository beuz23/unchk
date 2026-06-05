package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "formations")
public class Formation {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String nom;

    private String description;

    private String dateDebut;

    private String dateFin;

    private String typeFormation;

    private String niveau;

    private Double montantFinancement;

    private String typeFinancement;

    private Integer nombreHommes;

    private Integer nombreFemmes;

    public Formation() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(
            String nom
    ) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description
    ) {
        this.description = description;
    }

    public String getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(
            String dateDebut
    ) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public void setDateFin(
            String dateFin
    ) {
        this.dateFin = dateFin;
    }

    public String getTypeFormation() {
        return typeFormation;
    }

    public void setTypeFormation(
            String typeFormation
    ) {
        this.typeFormation = typeFormation;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(
            String niveau
    ) {
        this.niveau = niveau;
    }

    public Double getMontantFinancement() {
        return montantFinancement;
    }

    public void setMontantFinancement(
            Double montantFinancement
    ) {
        this.montantFinancement =
                montantFinancement;
    }

    public String getTypeFinancement() {
        return typeFinancement;
    }

    public void setTypeFinancement(
            String typeFinancement
    ) {
        this.typeFinancement =
                typeFinancement;
    }

    public Integer getNombreHommes() {
        return nombreHommes;
    }

    public void setNombreHommes(
            Integer nombreHommes
    ) {
        this.nombreHommes =
                nombreHommes;
    }

    public Integer getNombreFemmes() {
        return nombreFemmes;
    }

    public void setNombreFemmes(
            Integer nombreFemmes
    ) {
        this.nombreFemmes =
                nombreFemmes;
    }

}