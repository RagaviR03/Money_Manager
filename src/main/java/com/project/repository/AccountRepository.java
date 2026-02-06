package com.project.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.project.model.Account;

public interface AccountRepository extends MongoRepository<Account, String> {
}

