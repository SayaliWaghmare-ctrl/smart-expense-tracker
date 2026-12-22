package com.sayali.smart_expense_tracker.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sayali.smart_expense_tracker.entity.Budget;
import com.sayali.smart_expense_tracker.entity.BudgetCategoryBreakdown;
import com.sayali.smart_expense_tracker.entity.User;
import com.sayali.smart_expense_tracker.repository.BudgetRepository;
import com.sayali.smart_expense_tracker.repository.UserRepository;

@Service
public class BudgetServiceImpl implements BudgetService{

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	BudgetRepository budgetRepository;
	
	@Autowired
	ExpenseService expenseService;
	
	@Override
	public Budget createBudget(Budget budget, String username) {
		
		User user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found"));
        
		if(budgetRepository.existsByUserUsernameAndCategoryAndMonthAndYear(username, budget.getCategory(), budget.getMonth(), budget.getYear()))
		  {
			 throw new RuntimeException("This budget already exists for the selected category and month!");       
		  }
		
		budget.setUser(user);
        budget.setCreatedAt(LocalDate.now());
        
		return budgetRepository.save(budget);
	}

	@Override
	public void deleteBudget(Long id) {
		
		if(!budgetRepository.existsById(id))
		{
			throw new RuntimeException("Budget not found with Id "+id);
		}
		
		budgetRepository.deleteById(id);
	}

	@Override
	public Budget updateBudget(Long id, Budget budget) {
		
		Budget existBudget = budgetRepository.findById(id).orElseThrow(()-> new RuntimeException("Budget not found with id "+id));
		
		existBudget.setAmount(budget.getAmount());
		existBudget.setMonth(budget.getMonth());
		existBudget.setYear(budget.getYear());
		existBudget.setCategory(budget.getCategory());
		
		return budgetRepository.save(existBudget);
	}

	@Override
	public Budget getBudgetById(Long id) {
		
		return budgetRepository.findById(id).orElseThrow(() -> new RuntimeException("Budget not found with id "+id));
	}

	@Override
	public @Nullable Object getCategoryBudgets(String username, Integer month, Integer year) {
		// TODO Auto-generated method stub
		return "";
	}

	@Override
	public List<Budget> getBudgetsForOverview(String username, int month, int year, Long categoryId) {
		
		return budgetRepository.findBudgetsForOverview(username, month, year, categoryId);
	}

	@Override
	public BigDecimal calculateTotalBudget(String username, Integer month, Integer year, Long categoryId) {
		// TODO Auto-generated method stub
		return budgetRepository.calculateTotalBudget(username, month, year, categoryId);
	}

	@Override
	public BigDecimal calculateTotalSpent(String username, Integer month, Integer year, Long categoryId) {
		// TODO Auto-generated method stub
		return expenseService.calculateTotalSpent(username, month, year, categoryId);
	}

	@Override
	public List<BudgetCategoryBreakdown> getCategoryBreakdown(String username, Integer month, Integer year, Long categoryId) {
		
		 List<Budget> budgets = budgetRepository.findBudgetsForOverview(username, month, year, categoryId);

		    List<BudgetCategoryBreakdown> breakdownList = new java.util.ArrayList<>();

		    for (Budget budget : budgets) {

		        BigDecimal budgetAmount = budget.getAmount();

		        BigDecimal spentAmount = expenseService.calculateTotalSpent(username,month,year,budget.getCategory().getId());

		        if (spentAmount == null) {
		            spentAmount = BigDecimal.ZERO;
		        }

		        BigDecimal remainingAmount = budgetAmount.subtract(spentAmount);

		        BigDecimal usagePercentage = BigDecimal.ZERO;

		        if (budgetAmount.compareTo(BigDecimal.ZERO) > 0) {

		            usagePercentage = spentAmount
		                    .multiply(BigDecimal.valueOf(100))
		                    .divide(budgetAmount, 2,
		                            java.math.RoundingMode.HALF_UP);
		        }

		        BudgetCategoryBreakdown dto = new BudgetCategoryBreakdown(
		                                          budget.getCategory(),
		                                          budgetAmount,
		                                          spentAmount,
		                                          remainingAmount,
		                                          usagePercentage);

		        breakdownList.add(dto);
		    }

		    return breakdownList;
	}
	
}
