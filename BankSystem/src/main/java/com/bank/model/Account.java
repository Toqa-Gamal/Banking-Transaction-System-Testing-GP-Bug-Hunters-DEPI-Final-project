package com.bank.model;

public class Account {
    private final int accountNumber;
    private final String owner;
    private double balance;

    public Account(int accountNumber, String owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "Account #" + accountNumber + " | " + owner + " | Balance: " + balance;
    }
}