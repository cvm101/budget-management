package com.example.budget_management.Service;

import com.example.budget_management.Entity.Transaction;
import com.example.budget_management.Repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Optional<Transaction> getTransactionById(Long id) {
        return transactionRepository.findById(id);
    }

    public List<Transaction> getTransactionsByCategory(Long categoryId) {
        return transactionRepository.findByCategoryId(categoryId);
    }

    public List<Transaction> getTransactionsByPayee(Long payeeId) {
        return transactionRepository.findByPayeeId(payeeId);
    }

    public List<Transaction> getTransactionsByCategoryAndPayee(Long categoryId, Long payeeId) {
        return transactionRepository.findByCategoryIdAndPayeeId(categoryId, payeeId);
    }

    public List<Transaction> getTransactionsByDateRange(LocalDate startDate, LocalDate endDate) {
        return transactionRepository.findByDateBetween(startDate, endDate);
    }

    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public BigDecimal getTotalExpensesByCategory(Long categoryId) {
        BigDecimal total = transactionRepository.sumExpensesByCategoryId(categoryId);
        return total != null ? total : BigDecimal.ZERO;
    }

    public BigDecimal getTotalByPayee(Long payeeId) {
        BigDecimal total = transactionRepository.sumTransactionsByPayeeId(payeeId);
        return total != null ? total : BigDecimal.ZERO;
    }

    public BigDecimal getTotalByType(Transaction.TransactionType type) {
        BigDecimal total = transactionRepository.sumByTransactionType(type);
        return total != null ? total : BigDecimal.ZERO;
    }

    public BigDecimal getTotalIncome() {
        return getTotalByType(Transaction.TransactionType.INCOME);
    }

    public BigDecimal getTotalExpenses() {
        return getTotalByType(Transaction.TransactionType.EXPENSE);
    }
}
