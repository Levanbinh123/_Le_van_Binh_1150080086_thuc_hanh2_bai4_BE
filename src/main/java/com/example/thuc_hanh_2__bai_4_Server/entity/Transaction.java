package com.example.thuc_hanh_2__bai_4_Server.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private Double amount;
    private LocalDate date;

    private String category;
    public Transaction() {
    }

    public Transaction(int id, Double amount, LocalDate date, String category) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.category = category;
    }
}
