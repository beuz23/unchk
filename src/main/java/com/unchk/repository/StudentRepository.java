package com.unchk.repository;

import com.unchk.models.Student;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
extends JpaRepository<Student, Long> {
}