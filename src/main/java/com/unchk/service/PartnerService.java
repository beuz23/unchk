package com.unchk.service;

import com.unchk.models.Partner;
import com.unchk.repository.PartnerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartnerService {

    private final PartnerRepository partnerRepository;

    public PartnerService(
            PartnerRepository partnerRepository
    ) {

        this.partnerRepository =
                partnerRepository;

    }

    public List<Partner> getAll() {

        return partnerRepository.findAll();

    }

    public Partner create(
            Partner partner
    ) {

        return partnerRepository.save(
                partner
        );

    }

    public Partner update(

            Long id,

            Partner partner

    ) {

        Partner existing =
                partnerRepository
                        .findById(id)
                        .orElseThrow();

        existing.setName(
                partner.getName()
        );

        existing.setSector(
                partner.getSector()
        );

        existing.setContactPerson(
                partner.getContactPerson()
        );

        existing.setEmail(
                partner.getEmail()
        );

        existing.setPhone(
                partner.getPhone()
        );

        existing.setPartnerType(
                partner.getPartnerType()
        );

        existing.setAgreementDate(
                partner.getAgreementDate()
        );

        existing.setPartnershipStatus(
                partner.getPartnershipStatus()
        );

        return partnerRepository.save(
                existing
        );

    }

    public void delete(
            Long id
    ) {

        partnerRepository.deleteById(
                id
        );

    }

}