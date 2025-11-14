package com.mybank.accountservice.service.impl;

import com.mybank.accountservice.dto.*;
import com.mybank.accountservice.entity.Account;
import com.mybank.accountservice.exception.*;
import com.mybank.accountservice.repository.AccountRepository;
import com.mybank.accountservice.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    @Override
    public Account createAccount(AccountRequest req) {
        Account account = Account.builder()
                .userId(req.getUserId())
                .accountNumber(UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .accountType(req.getAccountType())
                .balance(req.getInitialDeposit())
                .status("ACTIVE")
                .build();
        return repository.save(account);
    }

    @Override
    public Account getAccount(String accountNumber) {
        return repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }

    @Override
    public List<Account> getUserAccounts(Long userId) {
        return repository.findByUserId(userId);
    }

    @Override
    @Transactional
    public void transferFunds(TransferRequest request) {
        if (request.getSourceAccount().equals(request.getTargetAccount()))
            throw new IllegalArgumentException("Source and target accounts cannot be the same");

        Account source = getAccount(request.getSourceAccount());
        Account target = getAccount(request.getTargetAccount());

        if (source.getBalance().compareTo(request.getAmount()) < 0)
            throw new InsufficientBalanceException("Insufficient balance");

        source.setBalance(source.getBalance().subtract(request.getAmount()));
        target.setBalance(target.getBalance().add(request.getAmount()));

        repository.save(source);
        repository.save(target);
    }
}
