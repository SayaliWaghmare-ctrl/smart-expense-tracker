package com.sayali.smart_expense_tracker.service;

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
		
		return goalRepository.save(goals);
	}

}
