package com.unchk.repository;

import com.unchk.models.Graduate;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GraduateRepository
        extends JpaRepository<Graduate, Long> {
}