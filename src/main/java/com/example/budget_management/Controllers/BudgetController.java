package com.example.budget_management.Controllers;

import com.example.budget_management.Entity.Budget;
import com.example.budget_management.Service.BudgetService;
import com.example.budget_management.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/budgets")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listBudgets(Model model) {
        model.addAttribute("budgets", budgetService.getAllBudgets());
        model.addAttribute("activeBudgets", budgetService.getActiveBudgets());
        return "budgets/list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        Budget budget = new Budget();
        budget.setStartDate(LocalDate.now());
        budget.setEndDate(LocalDate.now().plusMonths(1));

        model.addAttribute("budget", budget);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "budgets/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Budget> budget = budgetService.getBudgetById(id);
        if (budget.isPresent()) {
            model.addAttribute("budget", budget.get());
            model.addAttribute("categories", categoryService.getAllCategories());
            return "budgets/form";
        }
        return "redirect:/budgets";
    }

    @PostMapping("/save")
    public String saveBudget(@ModelAttribute Budget budget, RedirectAttributes redirectAttributes) {
        try {
            budgetService.saveBudget(budget);
            redirectAttributes.addFlashAttribute("successMessage", "Budget saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving budget: " + e.getMessage());
        }
        return "redirect:/budgets";
    }

    @GetMapping("/delete/{id}")
    public String deleteBudget(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            budgetService.deleteBudget(id);
            redirectAttributes.addFlashAttribute("successMessage", "Budget deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting budget: " + e.getMessage());
        }
        return "redirect:/budgets";
    }
}
