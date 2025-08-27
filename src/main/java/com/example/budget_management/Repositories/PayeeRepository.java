package com.example.budget_management.Repositories;

import com.example.budget_management.Entity.Payee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PayeeRepository extends JpaRepository<Payee, Long> {
    Optional<Payee> findByName(String name);

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.payee.id = :payeeId")
    long countTransactionsByPayeeId(Long payeeId);
}
