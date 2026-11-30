package com.bank.exception;
public class AccountNotFoundException extends BankException {
    public AccountNotFoundException(int accountNumber) {
        super("Account not found: " + accountNumber);
    }
}