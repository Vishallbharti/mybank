package com.mybank.accountservice.exception;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(String msg) { super(msg); }
}
