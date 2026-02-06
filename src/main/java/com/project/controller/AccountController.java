package com.project.controller;

import lombok.*;
import org.springframework.web.bind.annotation.*;

import com.project.dto.TransferRequest;
import com.project.model.Account;
import com.project.repository.AccountRepository;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountRepository accountRepository;

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountRepository.save(account);
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @PostMapping("/transfer")
    public void transfer(@RequestBody TransferRequest request) {

        Account from = accountRepository.findById(request.getFromAccountId()).orElseThrow();
        Account to = accountRepository.findById(request.getToAccountId()).orElseThrow();

        from.setBalance(from.getBalance() - request.getAmount());
        to.setBalance(to.getBalance() + request.getAmount());

        accountRepository.save(from);
        accountRepository.save(to);
    }
}

