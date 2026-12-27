package com.sayali.smart_expense_tracker.controller;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sayali.smart_expense_tracker.entity.GoalStatus;
import com.sayali.smart_expense_tracker.entity.Goals;
import com.sayali.smart_expense_tracker.repository.SavingGoalRepository;
import com.sayali.smart_expense_tracker.service.SavingGaolService;
import com.sayali.smart_expense_tracker.dto.GoalProgressDTO;

@Controller
@RequestMapping("/savings-goals")
public class SavingGoalsController {

	@Autowired
	SavingGaolService savingGoalService;
	
	@Autowired
	SavingGoalRepository goalRepository;
	
	@GetMapping("/create-goals")
	public String createGoals(Model model)
	{
		model.addAttribute("savingsGoal", new Goals());
		return "saving goals/create-goal";
	}
	
	@PostMapping("/save")
	public String saveGoal(@ModelAttribute("savingsGoal") Goals goals, Authentication authentication, RedirectAttributes redirectAttributes)
	{
		try {
		   String username = authentication.getName();
		   savingGoalService.save(goals,username);
		   redirectAttributes.addFlashAttribute("successMessage", "Goal added successfully !");
		   
		}catch(Exception e) {
			
			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
		}
		return "redirect:/savings-goals/create-goals";
	}
	
	@GetMapping("/goal-list")
	public String viewGoals(Model model, Authentication authentication)
	{
		String username = authentication.getName();
		List<Goals> goalCards = savingGoalService.getGoalsByUsername(username);
		
		long totalGoals = goalCards.size();

		BigDecimal totalSaved = goalCards.stream()
		                        .map(g -> g.getCurrentSavings() != null
		                        ? g.getCurrentSavings()
		                        : BigDecimal.ZERO)
		                        .reduce(BigDecimal.ZERO, BigDecimal::add);

		long activeGoals = goalCards.stream()
		        .filter(g -> g.getStatus() == GoalStatus.ACTIVE)
		        .count();

		long completedGoals = goalCards.stream()
		        .filter(g -> g.getStatus() == GoalStatus.COMPLETED)
		        .count();

		model.addAttribute("totalGoals", totalGoals);
		model.addAttribute("totalSaved", totalSaved);
		model.addAttribute("activeGoals", activeGoals);
		model.addAttribute("completedGoals", completedGoals);
		model.addAttribute("goalCards", goalCards);
		
		return "saving goals/view-goals";
		
	}
	@PostMapping("/delete-goal/{id}")
	public String deleteGoals(@PathVariable Long id, RedirectAttributes redirectAttributes)
	{
		savingGoalService.deleteSavingGaols(id);
		
		return "redirect:/savings-goals/goal-list";		
	}
}
