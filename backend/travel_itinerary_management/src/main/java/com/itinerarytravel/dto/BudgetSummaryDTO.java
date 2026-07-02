package com.itinerarytravel.dto;

import java.math.BigDecimal;

public class BudgetSummaryDTO {

    private BigDecimal budget;

    private BigDecimal totalExpense;

    private BigDecimal remainingBudget;

    public BudgetSummaryDTO() {
    }

    public BudgetSummaryDTO(BigDecimal budget,
                            BigDecimal totalExpense,
                            BigDecimal remainingBudget) {

        this.budget = budget;
        this.totalExpense = totalExpense;
        this.remainingBudget = remainingBudget;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(BigDecimal totalExpense) {
        this.totalExpense = totalExpense;
    }

    public BigDecimal getRemainingBudget() {
        return remainingBudget;
    }

    public void setRemainingBudget(BigDecimal remainingBudget) {
        this.remainingBudget = remainingBudget;
    }
}