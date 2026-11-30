package com.bank.exception;
public class InvalidAmountException extends BankException {
    public InvalidAmountException(double amount) {
        super("Invalid amount: " + amount + " (must be greater than 0)");
    }
}