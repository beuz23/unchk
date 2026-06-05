package com.unchk.repository;

import com.unchk.models.Budget;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository
        extends JpaRepository<Budget, Long> {
}