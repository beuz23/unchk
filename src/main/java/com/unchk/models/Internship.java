package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "internships")
public class Internship {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String studentName;

    private String partnerName;

    private String tutorName;

    private String startDate;

    private String endDate;

    private String status;

    private String contactPhone;

    private String contactEmail;

    @Column(length = 5000)
    private String internshipReport;

    private String insertionType;

    private String employerName;

    public Internship() {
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

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(
            String partnerName
    ) {
        this.partnerName = partnerName;
    }

    public String getTutorName() {
        return tutorName;
    }

    public void setTutorName(
            String tutorName
    ) {
        this.tutorName = tutorName;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(
            String startDate
    ) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(
            String endDate
    ) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status
    ) {
        this.status = status;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(
            String contactPhone
    ) {
        this.contactPhone = contactPhone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(
            String contactEmail
    ) {
        this.contactEmail = contactEmail;
    }

    public String getInternshipReport() {
        return internshipReport;
    }

    public void setInternshipReport(
            String internshipReport
    ) {
        this.internshipReport = internshipReport;
    }

    public String getInsertionType() {
        return insertionType;
    }

    public void setInsertionType(
            String insertionType
    ) {
        this.insertionType = insertionType;
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(
            String employerName
    ) {
        this.employerName = employerName;
    }

}