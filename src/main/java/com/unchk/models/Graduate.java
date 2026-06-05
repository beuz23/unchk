package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "graduates")
public class Graduate {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String studentName;

    private String graduationYear;

    private String employmentType;

    private String companyName;

    private String position;

    private String sector;

    private String employmentDate;

    private String status;

    public Graduate() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(
            String studentName
    ) {
        this.studentName = studentName;
    }

    public String getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(
            String graduationYear
    ) {
        this.graduationYear = graduationYear;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(
            String employmentType
    ) {
        this.employmentType = employmentType;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(
            String companyName
    ) {
        this.companyName = companyName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(
            String position
    ) {
        this.position = position;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(
            String sector
    ) {
        this.sector = sector;
    }

    public String getEmploymentDate() {
        return employmentDate;
    }

    public void setEmploymentDate(
            String employmentDate
    ) {
        this.employmentDate = employmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status
    ) {
        this.status = status;
    }

}