package com.sayali.smart_expense_tracker.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sayali.smart_expense_tracker.entity.Goals;
import com.sayali.smart_expense_tracker.entity.User;
import com.sayali.smart_expense_tracker.repository.SavingGoalRepository;
import com.sayali.smart_expense_tracker.repository.UserRepository;

@Service
public class SavingGaolServiceImpl implements SavingGaolService{

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	SavingGoalRepository goalRepository;
	
	@Override
	public Goals save(Goals goals, String username) {
		
		User user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found"));
		
		goals.setGoalName(goals.getGoalName());
		goals.setTargetAmount(goals.getTargetAmount());
		goals.setTargetDate(goals.getTargetDate());
		goals.setDescription(goals.getDescription());
		goals.setStatus(goals.getStatus());
		goals.setUser(user);
		
		if (goals.getCurrentSavings() == null) {
	        goals.setCurrentSavings(BigDecimal.ZERO);
	    }
		
		if (goals.getCurrentSavings().compareTo(goals.getTargetAmount()) > 0) {
		    throw new IllegalArgumentException(
		            "Current savings cannot exceed target amount");
		}
		
		return goalRepository.save(goals);
	}

	@Override
	public void calculateGoalProgress(Goals goal) {
		
		    BigDecimal targetAmount = goal.getTargetAmount();

	        BigDecimal currentSavings = goal.getCurrentSavings();

	        // Calculate remaining amount
	        BigDecimal remainingAmount =
	                targetAmount.subtract(currentSavings);

	        goal.setRemainingAmount(remainingAmount);

	        // Calculate progress percentage
	        double progressPercentage = currentSavings
	                .multiply(BigDecimal.valueOf(100))
	                .divide(targetAmount, 2, RoundingMode.HALF_UP)
	                .doubleValue();

	        goal.setProgressPercentage(progressPercentage);
	        
	        //Monthly Saving
	        LocalDate today = LocalDate.now();

	        long monthsRemaining = ChronoUnit.MONTHS.between(
	                YearMonth.from(today),
	                YearMonth.from(goal.getTargetDate())
	        );

	        if (goal.getTargetDate().isAfter(today)) {

	            monthsRemaining = Math.max(1, monthsRemaining);

	            BigDecimal monthlyRequired = remainingAmount.divide(
	                    BigDecimal.valueOf(monthsRemaining),
	                    2,
	                    RoundingMode.HALF_UP
	            );

	            goal.setMonthlySavingsRequired(monthlyRequired);

	        } else {
	            goal.setMonthlySavingsRequired(BigDecimal.ZERO);
	        }
	    }

	@Override
	public List<Goals> getGoalsByUsername(String username) {

		  List<Goals> goalCards = goalRepository.findByUserUsername(username);

	        for (Goals goal : goalCards) {
	            calculateGoalProgress(goal);
	        }

	        return goalCards;
	}

	@Override
	public void deleteGoal(Long id, String username) {
		
		Goals goal = goalRepository.findByIdAndUserUsername(id, username)
	                                .orElseThrow(() ->
	                                 new RuntimeException("Goal not found"));

	    goalRepository.delete(goal);
	}

	@Override
	public void deleteSavingGaols(Long id) {
		
		if(! goalRepository.existsById(id))
		{
			throw new RuntimeException("Expense not found with id "+id);
		}
		
		goalRepository.deleteById(id);
	}

}
