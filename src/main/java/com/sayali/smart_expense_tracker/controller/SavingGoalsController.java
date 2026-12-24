package com.sayali.smart_expense_tracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sayali.smart_expense_tracker.entity.CreateGoals;

@Controller
@RequestMapping("/goals")
public class SavingGoalsController {

	@GetMapping("/create-goals")
	public String createGoals(Model model)
	{
         
		model.addAttribute("savingsGoal", new CreateGoals());
		return "saving goals/create-goal";
	}
	
	
}
