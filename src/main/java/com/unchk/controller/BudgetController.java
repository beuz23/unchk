package com.unchk.controller;

import com.unchk.models.Budget;
import com.unchk.service.BudgetService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@CrossOrigin("*")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(
            BudgetService budgetService
    ) {

        this.budgetService =
                budgetService;

    }

    @GetMapping
    public List<Budget> getAll() {

        return budgetService.getAll();

    }

    @PostMapping
    public Budget create(

            @RequestBody
            Budget budget

    ) {

        return budgetService.create(
                budget
        );

    }

    @PutMapping("/{id}")
    public Budget update(

            @PathVariable
            Long id,

            @RequestBody
            Budget budget

    ) {

        return budgetService.update(
                id,
                budget
        );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        budgetService.delete(
                id
        );

    }

}