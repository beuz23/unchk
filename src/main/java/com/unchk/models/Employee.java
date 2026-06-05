package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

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

    private String position;

    private String department;

    private String hireDate;

    private String personnelType;

    private String matricule;

    public Employee() {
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

    public String getPosition() {
        return position;
    }

    public void setPosition(
            String position
    ) {
        this.position = position;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(
            String department
    ) {
        this.department = department;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(
            String hireDate
    ) {
        this.hireDate = hireDate;
    }

    public String getPersonnelType() {
        return personnelType;
    }

    public void setPersonnelType(
            String personnelType
    ) {
        this.personnelType =
                personnelType;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(
            String matricule
    ) {
        this.matricule = matricule;
    }

}