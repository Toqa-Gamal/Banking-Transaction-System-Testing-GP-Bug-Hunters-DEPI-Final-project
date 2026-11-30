package com.bank.service;

import com.bank.db.DatabaseManager;
import com.bank.exception.*;
import com.bank.model.Account;
import com.bank.model.Transaction;

import java.util.List;

public class BankService {
    private final DatabaseManager db = new DatabaseManager();

    public Account createAccount(String owner, double initialBalance) throws BankException {
        if (owner == null || owner.isBlank()) throw new BankException("Owner name is required");
        if (initialBalance < 0) throw new InvalidAmountException(initialBalance);
        return db.createAccount(owner.trim(), initialBalance);
    }

    public Account getAccount(int accountNumber) throws BankException {
        Account acc = db.findAccount(accountNumber);
        if (acc == null) throw new AccountNotFoundException(accountNumber);
        return acc;
    }

    public void deposit(int accountNumber, double amount) throws BankException {
        if (amount <= 0) throw new InvalidAmountException(amount);
        Account acc = getAccount(accountNumber);
        db.applyTransaction(accountNumber, "DEPOSIT", amount, acc.getBalance() + amount);
    }

    public void withdraw(int accountNumber, double amount) throws BankException {
        if (amount <= 0) throw new InvalidAmountException(amount);
        Account acc = getAccount(accountNumber);
        if (amount > acc.getBalance()) throw new InsufficientFundsException(acc.getBalance(), amount);
        db.applyTransaction(accountNumber, "WITHDRAW", amount, acc.getBalance() - amount);
    }

    public List<Transaction> getHistory(int accountNumber) throws BankException {
        getAccount(accountNumber); // validates the account exists
        return db.getTransactions(accountNumber);
    }
}