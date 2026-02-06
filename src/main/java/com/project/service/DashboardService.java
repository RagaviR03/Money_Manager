package com.project.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.project.model.Transaction;
import com.project.repository.TransactionRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public Map<String, Double> getSummary(LocalDate start, LocalDate end) {

        List<Transaction> transactions =
                transactionRepository.findByTransactionDateBetween(
                        start.atStartOfDay(),
                        end.atTime(23, 59, 59)
                );

        double income = transactions.stream()
                .filter(t -> t.getType().equals("INCOME"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double expense = transactions.stream()
                .filter(t -> t.getType().equals("EXPENSE"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        Map<String, Double> result = new HashMap<>();
        result.put("income", income);
        result.put("expense", expense);

        return result;
    }
}

