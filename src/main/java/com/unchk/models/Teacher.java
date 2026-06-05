package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "teachers")
public class Teacher {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String firstname;

    private String lastname;

    private String email;

    private String phone;

    private String specialite;

    private String typeFormateur;

    public Teacher() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(
            String firstname
    ) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(
            String lastname
    ) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(
            String email
    ) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(
            String phone
    ) {
        this.phone = phone;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(
            String specialite
    ) {
        this.specialite = specialite;
    }

    public String getTypeFormateur() {
        return typeFormateur;
    }

    public void setTypeFormateur(
            String typeFormateur
    ) {
        this.typeFormateur =
                typeFormateur;
    }

}