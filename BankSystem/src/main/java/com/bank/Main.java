package com.bank;

import com.bank.exception.BankException;
import com.bank.model.Transaction;
import com.bank.service.BankService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("\n1) Create account  2) Deposit  3) Withdraw  4) Balance  5) History  0) Exit");
            System.out.print("Choice: ");
            String choice = in.nextLine().trim();
            if (choice.equals("0")) break;

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Owner name: ");
                        String name = in.nextLine();
                        System.out.print("Initial balance: ");
                        double initial = Double.parseDouble(in.nextLine());
                        System.out.println("Created: " + bank.createAccount(name, initial));
                    }
                    case "2" -> {
                        System.out.print("Account #: ");
                        int acc = Integer.parseInt(in.nextLine());
                        System.out.print("Amount: ");
                        bank.deposit(acc, Double.parseDouble(in.nextLine()));
                        System.out.println("Deposit done. " + bank.getAccount(acc));
                    }
                    case "3" -> {
                        System.out.print("Account #: ");
                        int acc = Integer.parseInt(in.nextLine());
                        System.out.print("Amount: ");
                        bank.withdraw(acc, Double.parseDouble(in.nextLine()));
                        System.out.println("Withdraw done. " + bank.getAccount(acc));
                    }
                    case "4" -> {
                        System.out.print("Account #: ");
                        System.out.println(bank.getAccount(Integer.parseInt(in.nextLine())));
                    }
                    case "5" -> {
                        System.out.print("Account #: ");
                        for (Transaction t : bank.getHistory(Integer.parseInt(in.nextLine()))) {
                            System.out.println(t);
                        }
                    }
                    default -> System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid number");
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Bye!");
    }
}
