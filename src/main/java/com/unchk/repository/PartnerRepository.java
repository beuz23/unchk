package com.unchk.repository;

import com.unchk.models.Partner;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PartnerRepository
        extends JpaRepository<Partner, Long> {
}