package com.example.budget_management.Repositories;

import com.example.budget_management.Entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {

    List<Budget> findByCategoryId(Long categoryId);

    List<Budget> findByStartDateBeforeAndEndDateAfter(LocalDate date1, LocalDate date2);

    @Query("SELECT b FROM Budget b WHERE :currentDate BETWEEN b.startDate AND b.endDate")
    List<Budget> findActiveBudgets(@Param("currentDate") LocalDate currentDate);

    @Query("SELECT SUM(b.allocatedAmount) FROM Budget b WHERE b.category.id = :categoryId")
    BigDecimal sumAllocatedAmountByCategoryId(@Param("categoryId") Long categoryId);
}
