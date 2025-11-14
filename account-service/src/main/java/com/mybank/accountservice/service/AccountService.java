package com.mybank.accountservice.service;

import com.mybank.accountservice.dto.*;
import com.mybank.accountservice.entity.Account;
import java.util.List;

public interface AccountService {
    Account createAccount(AccountRequest request);
    Account getAccount(String accountNumber);
    List<Account> getUserAccounts(Long userId);
    void transferFunds(TransferRequest request);
}
