package com.sayali.smart_expense_tracker.entity;

import java.math.BigDecimal;
import com.sayali.smart_expense_tracker.entity.Categories;

public class BudgetCategoryBreakdown {

    private Categories category;
    private BigDecimal budgetAmount;
    private BigDecimal spentAmount;
    private BigDecimal remainingAmount;
    private BigDecimal usagePercentage;

    public BudgetCategoryBreakdown(
            Categories category,
            BigDecimal budgetAmount,
            BigDecimal spentAmount,
            BigDecimal remainingAmount,
            BigDecimal usagePercentage) {

        this.category = category;
        this.budgetAmount = budgetAmount;
        this.spentAmount = spentAmount;
        this.remainingAmount = remainingAmount;
        this.usagePercentage = usagePercentage;
    }

    public Categories getCategory() {
        return category;
    }

    public BigDecimal getBudgetAmount() {
        return budgetAmount;
    }

    public BigDecimal getSpentAmount() {
        return spentAmount;
    }

    public BigDecimal getRemainingAmount() {
        return remainingAmount;
    }

    public BigDecimal getUsagePercentage() {
        return usagePercentage;
    }
}

