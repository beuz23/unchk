package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "partners")
public class Partner {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String name;

    private String sector;

    private String contactPerson;

    private String email;

    private String phone;

    private String partnerType;

    private String agreementDate;

    private String partnershipStatus;

    public Partner() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(
            String name
    ) {
        this.name = name;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(
            String sector
    ) {
        this.sector = sector;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(
            String contactPerson
    ) {
        this.contactPerson =
                contactPerson;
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

    public String getPartnerType() {
        return partnerType;
    }

    public void setPartnerType(
            String partnerType
    ) {
        this.partnerType =
                partnerType;
    }

    public String getAgreementDate() {
        return agreementDate;
    }

    public void setAgreementDate(
            String agreementDate
    ) {
        this.agreementDate =
                agreementDate;
    }

    public String getPartnershipStatus() {
        return partnershipStatus;
    }

    public void setPartnershipStatus(
            String partnershipStatus
    ) {
        this.partnershipStatus =
                partnershipStatus;
    }

}