package com.example.budget_management.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "budgets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Budget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal allocatedAmount;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // Method to calculate spent amount (will be implemented in service)
    @Transient
    private BigDecimal spentAmount = BigDecimal.ZERO;

    @Transient
    private BigDecimal remainingAmount = BigDecimal.ZERO;

    // Explicit setters for date fields to ensure they work
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    // Explicit getters for fields to ensure they work
    public Category getCategory() {
        return this.category;
    }

    public LocalDate getStartDate() {
        return this.startDate;
    }

    public LocalDate getEndDate() {
        return this.endDate;
    }

    public BigDecimal getAllocatedAmount() {
        return this.allocatedAmount;
    }

    // Manual getters/setters for @Transient fields to ensure they work properly
    public BigDecimal getSpentAmount() {
        return spentAmount != null ? spentAmount : BigDecimal.ZERO;
    }

    public void setSpentAmount(BigDecimal spentAmount) {
        this.spentAmount = spentAmount != null ? spentAmount : BigDecimal.ZERO;
    }

    public BigDecimal getRemainingAmount() {
        return remainingAmount != null ? remainingAmount : BigDecimal.ZERO;
    }

    public void setRemainingAmount(BigDecimal remainingAmount) {
        this.remainingAmount = remainingAmount != null ? remainingAmount : BigDecimal.ZERO;
    }
}
