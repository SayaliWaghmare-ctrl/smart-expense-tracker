package com.sayali.smart_expense_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sayali.smart_expense_tracker.entity.Goals;

public interface SavingGoalRepository extends JpaRepository<Goals, Long>{

	
}
