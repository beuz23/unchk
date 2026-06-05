package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String ine;

    private String firstname;

    private String lastname;

    private String birthDate;

    private String formation;

    private String promo;

    private String startYear;

    private String endYear;

    private String diplomas;

    private String otherFormations;

    private String gender;

    private String phone;

    private String email;

    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getIne() {
        return ine;
    }

    public void setIne(
            String ine
    ) {
        this.ine = ine;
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

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(
            String birthDate
    ) {
        this.birthDate = birthDate;
    }

    public String getFormation() {
        return formation;
    }

    public void setFormation(
            String formation
    ) {
        this.formation = formation;
    }

    public String getPromo() {
        return promo;
    }

    public void setPromo(
            String promo
    ) {
        this.promo = promo;
    }

    public String getStartYear() {
        return startYear;
    }

    public void setStartYear(
            String startYear
    ) {
        this.startYear = startYear;
    }

    public String getEndYear() {
        return endYear;
    }

    public void setEndYear(
            String endYear
    ) {
        this.endYear = endYear;
    }

    public String getDiplomas() {
        return diplomas;
    }

    public void setDiplomas(
            String diplomas
    ) {
        this.diplomas = diplomas;
    }

    public String getOtherFormations() {
        return otherFormations;
    }

    public void setOtherFormations(
            String otherFormations
    ) {
        this.otherFormations = otherFormations;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(
            String gender
    ) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(
            String phone
    ) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(
            String email
    ) {
        this.email = email;
    }

}