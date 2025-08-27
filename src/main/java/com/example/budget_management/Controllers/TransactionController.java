package com.example.budget_management.Controllers;

import com.example.budget_management.Entity.Transaction;
import com.example.budget_management.Service.TransactionService;
import com.example.budget_management.Service.CategoryService;
import com.example.budget_management.Service.PayeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private PayeeService payeeService;

    @GetMapping
    public String listTransactions(@RequestParam(required = false) Long categoryId,
                                 @RequestParam(required = false) Long payeeId,
                                 Model model) {
        List<Transaction> transactions;
        BigDecimal totalAmount = BigDecimal.ZERO;

        if (categoryId != null && payeeId != null) {
            transactions = transactionService.getTransactionsByCategoryAndPayee(categoryId, payeeId);
        } else if (categoryId != null) {
            transactions = transactionService.getTransactionsByCategory(categoryId);
            totalAmount = transactionService.getTotalExpensesByCategory(categoryId);
        } else if (payeeId != null) {
            transactions = transactionService.getTransactionsByPayee(payeeId);
            totalAmount = transactionService.getTotalByPayee(payeeId);
        } else {
            transactions = transactionService.getAllTransactions();
            totalAmount = transactionService.getTotalExpenses();
        }

        model.addAttribute("transactions", transactions);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("payees", payeeService.getAllPayees());
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("selectedPayeeId", payeeId);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("totalIncome", transactionService.getTotalIncome());
        model.addAttribute("totalExpenses", transactionService.getTotalExpenses());

        return "transactions/list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        Transaction transaction = new Transaction();
        transaction.setDate(LocalDate.now());
        transaction.setTime(LocalTime.now());

        model.addAttribute("transaction", transaction);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("payees", payeeService.getAllPayees());
        model.addAttribute("transactionTypes", Transaction.TransactionType.values());
        return "transactions/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Transaction> transaction = transactionService.getTransactionById(id);
        if (transaction.isPresent()) {
            model.addAttribute("transaction", transaction.get());
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("payees", payeeService.getAllPayees());
            model.addAttribute("transactionTypes", Transaction.TransactionType.values());
            return "transactions/form";
        }
        return "redirect:/transactions";
    }

    @PostMapping("/save")
    public String saveTransaction(@ModelAttribute Transaction transaction, RedirectAttributes redirectAttributes) {
        try {
            transactionService.saveTransaction(transaction);
            redirectAttributes.addFlashAttribute("successMessage", "Transaction saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving transaction: " + e.getMessage());
        }
        return "redirect:/transactions";
    }

    @GetMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            transactionService.deleteTransaction(id);
            redirectAttributes.addFlashAttribute("successMessage", "Transaction deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting transaction: " + e.getMessage());
        }
        return "redirect:/transactions";
    }
}
