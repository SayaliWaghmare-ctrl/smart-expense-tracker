package com.sayali.smart_expense_tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.sayali.smart_expense_tracker.entity.GoalStatus;

public class GoalProgressDTO {

	private Long id;
    private String goalName;
    private BigDecimal targetAmount;
    private BigDecimal currentSavings;
    private BigDecimal remainingAmount;
    private BigDecimal progressPercentage;
    private LocalDate targetDate;
    private String description;
    private GoalStatus status;
    
    
    // Generate getters and setters for all field
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getGoalName() {
		return goalName;
	}
	public void setGoalName(String goalName) {
		this.goalName = goalName;
	}
	public BigDecimal getTargetAmount() {
		return targetAmount;
	}
	public void setTargetAmount(BigDecimal targetAmount) {
		this.targetAmount = targetAmount;
	}
	public BigDecimal getCurrentSavings() {
		return currentSavings;
	}
	public void setCurrentSavings(BigDecimal currentSavings) {
		this.currentSavings = currentSavings;
	}
	public BigDecimal getRemainingAmount() {
		return remainingAmount;
	}
	public void setRemainingAmount(BigDecimal remainingAmount) {
		this.remainingAmount = remainingAmount;
	}
	public BigDecimal getProgressPercentage() {
		return progressPercentage;
	}
	public void setProgressPercentage(BigDecimal progressPercentage) {
		this.progressPercentage = progressPercentage;
	}
	public LocalDate getTargetDate() {
		return targetDate;
	}
	public void setTargetDate(LocalDate targetDate) {
		this.targetDate = targetDate;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public GoalStatus getStatus() {
		return status;
	}
	public void setStatus(GoalStatus status) {
		this.status = status;
	}
    
}
