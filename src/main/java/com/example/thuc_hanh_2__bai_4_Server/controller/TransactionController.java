package com.example.thuc_hanh_2__bai_4_Server.controller;

import com.example.thuc_hanh_2__bai_4_Server.entity.Transaction;
import com.example.thuc_hanh_2__bai_4_Server.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionRepository transactionRepository;
    @GetMapping("/summary")
    public ResponseEntity<List<Map<String, Object>>> getSummary() {
        return new ResponseEntity<>(transactionRepository.getSpendingByCategory(), HttpStatus.OK);
    }
    @GetMapping("")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return new ResponseEntity<>(transactionRepository.findAll(), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<com.example.thuc_hanh_2__bai_4_Server.entity.Transaction> createTransaction(@RequestBody Transaction transaction) {
       return new ResponseEntity<>(transactionRepository.save(transaction), HttpStatus.CREATED);
    }
}
