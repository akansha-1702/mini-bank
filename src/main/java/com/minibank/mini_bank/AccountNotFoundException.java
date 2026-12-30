package com.minibank.mini_bank;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(Long id) {
        super("Account "+id+" not found");
    }
}
