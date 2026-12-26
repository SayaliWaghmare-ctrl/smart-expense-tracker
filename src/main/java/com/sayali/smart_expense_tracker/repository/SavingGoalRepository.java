package com.sayali.smart_expense_tracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sayali.smart_expense_tracker.dto.GoalProgressDTO;
import com.sayali.smart_expense_tracker.entity.Goals;

public interface SavingGoalRepository extends JpaRepository<Goals, Long>{

	List<Goals> findByUserUsername(String username);
}
