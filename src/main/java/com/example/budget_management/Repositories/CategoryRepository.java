package com.example.budget_management.Repositories;

import com.example.budget_management.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.category.id = :categoryId")
    long countTransactionsByCategoryId(Long categoryId);
}
