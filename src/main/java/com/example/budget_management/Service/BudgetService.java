package com.example.budget_management.Service;

import com.example.budget_management.Entity.Budget;
import com.example.budget_management.Repositories.BudgetRepository;
import com.example.budget_management.Repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Budget> getAllBudgets() {
        List<Budget> budgets = budgetRepository.findAll();
        // Calculate spent and remaining amounts for each budget
        budgets.forEach(this::calculateBudgetAmounts);
        return budgets;
    }

    public Optional<Budget> getBudgetById(Long id) {
        Optional<Budget> budget = budgetRepository.findById(id);
        budget.ifPresent(this::calculateBudgetAmounts);
        return budget;
    }

    public List<Budget> getBudgetsByCategory(Long categoryId) {
        List<Budget> budgets = budgetRepository.findByCategoryId(categoryId);
        budgets.forEach(this::calculateBudgetAmounts);
        return budgets;
    }

    public List<Budget> getActiveBudgets() {
        List<Budget> budgets = budgetRepository.findActiveBudgets(LocalDate.now());
        budgets.forEach(this::calculateBudgetAmounts);
        return budgets;
    }

    public Budget saveBudget(Budget budget) {
        return budgetRepository.save(budget);
    }

    public void deleteBudget(Long id) {
        budgetRepository.deleteById(id);
    }

    private void calculateBudgetAmounts(Budget budget) {
        BigDecimal spentAmount = transactionRepository.sumExpensesByCategoryAndDateRange(
            budget.getCategory().getId(),
            budget.getStartDate(),
            budget.getEndDate()
        );

        budget.setSpentAmount(spentAmount != null ? spentAmount : BigDecimal.ZERO);
        budget.setRemainingAmount(budget.getAllocatedAmount().subtract(budget.getSpentAmount()));
    }

    public BigDecimal getTotalAllocatedByCategory(Long categoryId) {
        BigDecimal total = budgetRepository.sumAllocatedAmountByCategoryId(categoryId);
        return total != null ? total : BigDecimal.ZERO;
    }
}
