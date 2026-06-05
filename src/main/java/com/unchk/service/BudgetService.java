package com.unchk.service;

import com.unchk.models.Budget;
import com.unchk.repository.BudgetRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository
            budgetRepository;

    public BudgetService(
            BudgetRepository budgetRepository
    ) {

        this.budgetRepository =
                budgetRepository;

    }

    public List<Budget> getAll() {

        return budgetRepository
                .findAll();

    }

    public Budget create(
            Budget budget
    ) {

        return budgetRepository
                .save(
                        budget
                );

    }

    public Budget update(

            Long id,

            Budget budget

    ) {

        Budget existing =
                budgetRepository
                        .findById(id)
                        .orElseThrow();

        existing.setTitle(
                budget.getTitle()
        );

        existing.setCategory(
                budget.getCategory()
        );

        existing.setBudgetType(
                budget.getBudgetType()
        );

        existing.setAmount(
                budget.getAmount()
        );

        existing.setYearBudget(
                budget.getYearBudget()
        );

        existing.setResponsiblePerson(
                budget.getResponsiblePerson()
        );

        existing.setDescription(
                budget.getDescription()
        );

        return budgetRepository
                .save(
                        existing
                );

    }

    public void delete(
            Long id
    ) {

        budgetRepository
                .deleteById(
                        id
                );

    }

}