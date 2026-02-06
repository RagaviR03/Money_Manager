package com.project.controller;




import lombok.*;
import org.springframework.web.bind.annotation.*;

import com.project.dto.TransactionRequest;
import com.project.model.Transaction;
import com.project.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/income")
    public Transaction addIncome(@RequestBody TransactionRequest request) {
        return transactionService.addTransaction("INCOME", request);
    }

    @PostMapping("/expense")
    public Transaction addExpense(@RequestBody TransactionRequest request) {
        return transactionService.addTransaction("EXPENSE", request);
    }

    @GetMapping("/history")
    public List<Transaction> getHistory() {
        return transactionService.getAllTransactions();
    }

    @PutMapping("/{id}")
    public Transaction updateTransaction(
            @PathVariable String id,
            @RequestBody TransactionRequest request) {
        return transactionService.updateTransaction(id, request);
    }
}

