package com.unchk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "budgets")
public class Budget {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String title;

    private String category;

    private String budgetType;

    private Double amount;

    private String yearBudget;

    private String responsiblePerson;

    @Column(length = 5000)
    private String description;

    public Budget() {
    }

    public Long getId() {
        return id;
    }

    public void setId(
            Long id
    ) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(
            String title
    ) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(
            String category
    ) {
        this.category = category;
    }

    public String getBudgetType() {
        return budgetType;
    }

    public void setBudgetType(
            String budgetType
    ) {
        this.budgetType = budgetType;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(
            Double amount
    ) {
        this.amount = amount;
    }

    public String getYearBudget() {
        return yearBudget;
    }

    public void setYearBudget(
            String yearBudget
    ) {
        this.yearBudget = yearBudget;
    }

    public String getResponsiblePerson() {
        return responsiblePerson;
    }

    public void setResponsiblePerson(
            String responsiblePerson
    ) {
        this.responsiblePerson =
                responsiblePerson;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description
    ) {
        this.description = description;
    }

}