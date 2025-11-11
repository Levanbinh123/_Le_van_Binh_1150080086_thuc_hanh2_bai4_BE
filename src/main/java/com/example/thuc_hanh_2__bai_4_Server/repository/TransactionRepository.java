package com.example.thuc_hanh_2__bai_4_Server.repository;

import com.example.thuc_hanh_2__bai_4_Server.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Repository
public interface TransactionRepository  extends JpaRepository<Transaction, Integer> {
    @Query("SELECT t.category AS category, SUM(t.amount) AS total FROM Transaction t GROUP BY t.category")
    List<Map<String, Object>> getSpendingByCategory();
}
