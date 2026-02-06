package com.project.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.project.model.Transaction;

public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByType(String type);

    List<Transaction> findByTransactionDateBetween(
        LocalDateTime start, LocalDateTime end);

    List<Transaction> findByCategoryAndDivision(
        String category, String division);
}
