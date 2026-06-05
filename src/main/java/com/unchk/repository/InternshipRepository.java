package com.unchk.repository;

import com.unchk.models.Internship;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InternshipRepository
        extends JpaRepository<Internship, Long> {
}