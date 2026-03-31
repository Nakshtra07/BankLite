package model;

import java.util.*;
import java.time.*;

public abstract class Account {
    private int accountNumber;
    private String name;
    private int pin;
    protected double balance;
    protected List<String> transactions = new ArrayList<>();

    public Account(int accountNumber, String name, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public double getBalance() { return balance; }
    public int getPin() { return pin; }

    public boolean validatePin(int inputPin) {
        return this.pin == inputPin;
    }

    protected String getTime() {
        return LocalDateTime.now().toString();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        balance += amount;
        transactions.add("[" + getTime() + "] Deposited: " + amount);
        System.out.println("Amount deposited.");
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions.");
            return;
        }
        for (String t : transactions) {
            System.out.println(t);
        }
    }

    public abstract void withdraw(double amount);
}