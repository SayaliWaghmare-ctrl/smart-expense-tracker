package com.sayali.smart_expense_tracker.service;

import java.math.BigDecimal;
import java.util.List;
import org.jspecify.annotations.Nullable;
import com.sayali.smart_expense_tracker.entity.Budget;
import com.sayali.smart_expense_tracker.entity.BudgetCategoryBreakdown;

public interface BudgetService {

	public Budget createBudget(Budget budget, String username);
	
	public void deleteBudget(Long id);
	
	public Budget updateBudget(Long id, Budget budget);
	
	public Budget getBudgetById(Long id);

	public @Nullable Object getCategoryBudgets(String username, Integer month, Integer year);
	
	public List<Budget> getBudgetsForOverview(String username, int month, int year, Long categoryId);
	
	public BigDecimal calculateTotalBudget(String username, Integer month,Integer year, Long categoryId);
	
	public BigDecimal calculateTotalSpent(String username, Integer month,Integer year, Long categoryId);
	
	public List<BudgetCategoryBreakdown> getCategoryBreakdown(String username, Integer month, Integer year, Long categoryId);
}
