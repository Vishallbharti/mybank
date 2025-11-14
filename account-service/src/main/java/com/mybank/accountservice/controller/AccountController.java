package com.mybank.accountservice.controller;

import com.mybank.accountservice.dto.*;
import com.mybank.accountservice.entity.Account;
import com.mybank.accountservice.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public Account create(@Valid @RequestBody AccountRequest request) {
        return service.createAccount(request);
    }

    @GetMapping("/{accountNumber}")
    public Account getAccount(@PathVariable String accountNumber) {
        return service.getAccount(accountNumber);
    }

    @GetMapping("/user/{userId}")
    public List<Account> getUserAccounts(@PathVariable Long userId) {
        return service.getUserAccounts(userId);
    }

    @PostMapping("/transfer")
    public String transfer(@Valid @RequestBody TransferRequest request) {
        service.transferFunds(request);
        return "Transfer successful";
    }
}
