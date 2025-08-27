package com.example.budget_management.Service;

import com.example.budget_management.Entity.Payee;
import com.example.budget_management.Repositories.PayeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PayeeService {

    @Autowired
    private PayeeRepository payeeRepository;

    public List<Payee> getAllPayees() {
        return payeeRepository.findAll();
    }

    public Optional<Payee> getPayeeById(Long id) {
        return payeeRepository.findById(id);
    }

    public Optional<Payee> getPayeeByName(String name) {
        return payeeRepository.findByName(name);
    }

    public Payee savePayee(Payee payee) {
        return payeeRepository.save(payee);
    }

    public void deletePayee(Long id) {
        payeeRepository.deleteById(id);
    }

    public long getTransactionCount(Long payeeId) {
        return payeeRepository.countTransactionsByPayeeId(payeeId);
    }
}
