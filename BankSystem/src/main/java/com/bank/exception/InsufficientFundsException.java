// InsufficientFundsException.java
package com.bank.exception;
public class InsufficientFundsException extends BankException {
    public InsufficientFundsException(double balance, double amount) {
        super("Insufficient funds: balance " + balance + ", requested " + amount);
    }
}