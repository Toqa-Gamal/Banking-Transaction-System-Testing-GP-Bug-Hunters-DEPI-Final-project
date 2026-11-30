package com.bank.model;

public class Transaction {
    private final int id;
    private final int accountNumber;
    private final String type;      // DEPOSIT or WITHDRAW
    private final double amount;
    private final String createdAt;

    public Transaction(int id, int accountNumber, String type, double amount, String createdAt) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "#" + id + " | " + type + " | " + amount + " | " + createdAt;
    }
}
