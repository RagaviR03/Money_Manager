package com.project.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.project.dto.TransactionRequest;
import com.project.exception.EditTimeExceededException;
import com.project.exception.ResourceNotFoundException;
import com.project.model.Account;
import com.project.model.Transaction;
import com.project.repository.AccountRepository;
import com.project.repository.TransactionRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public Transaction addTransaction(String type, TransactionRequest request) {

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        if (type.equals("EXPENSE")) {
            account.setBalance(account.getBalance() - request.getAmount());
        } else {
            account.setBalance(account.getBalance() + request.getAmount());
        }

        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .type(type)
                .amount(request.getAmount())
                .category(request.getCategory())
                .division(request.getDivision())
                .description(request.getDescription())
                .accountId(request.getAccountId())
                .transactionDate(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction updateTransaction(String id, TransactionRequest request) {

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));

        long hours = Duration.between(transaction.getCreatedAt(), LocalDateTime.now()).toHours();
        if (hours > 12) {
            throw new EditTimeExceededException("Editing allowed only within 12 hours");
        }

        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setDivision(request.getDivision());
        transaction.setDescription(request.getDescription());

        return transactionRepository.save(transaction);
    }
}

