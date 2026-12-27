package com.sayali.smart_expense_tracker.service;

import java.util.List;
import com.sayali.smart_expense_tracker.entity.Goals;

public interface SavingGaolService {

	List<Goals> getGoalsByUsername(String username);
	
	Goals save(Goals goals, String username);

	void calculateGoalProgress(Goals goal);
	
	public void deleteGoal(Long id, String username);

	void deleteSavingGaols(Long id);
}
