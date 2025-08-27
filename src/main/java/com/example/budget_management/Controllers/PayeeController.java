package com.example.budget_management.Controllers;

import com.example.budget_management.Entity.Payee;
import com.example.budget_management.Service.PayeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/payees")
public class PayeeController {

    @Autowired
    private PayeeService payeeService;

    @GetMapping
    public String listPayees(Model model) {
        model.addAttribute("payees", payeeService.getAllPayees());
        return "payees/list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("payee", new Payee());
        return "payees/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Payee> payee = payeeService.getPayeeById(id);
        if (payee.isPresent()) {
            model.addAttribute("payee", payee.get());
            return "payees/form";
        }
        return "redirect:/payees";
    }

    @PostMapping("/save")
    public String savePayee(@ModelAttribute Payee payee, RedirectAttributes redirectAttributes) {
        try {
            payeeService.savePayee(payee);
            redirectAttributes.addFlashAttribute("successMessage", "Payee saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving payee: " + e.getMessage());
        }
        return "redirect:/payees";
    }

    @GetMapping("/delete/{id}")
    public String deletePayee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            payeeService.deletePayee(id);
            redirectAttributes.addFlashAttribute("successMessage", "Payee deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting payee: " + e.getMessage());
        }
        return "redirect:/payees";
    }
}
