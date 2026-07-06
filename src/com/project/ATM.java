package com.project;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class ATM {

    private int pin;
    private double balance;
    private String accountType;
    private ArrayList<String> statement;

    public ATM(int pin, double balance, String accountType) {
        this.pin = pin;
        this.balance = balance;
        this.accountType = accountType;
        this.statement = new ArrayList<>();
    }

    // Show Account Type
    public void showAccountType() {
        System.out.println("Account Type : " + accountType);
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("\n===== BALANCE INQUIRY =====");
        System.out.println("Available Balance : ₹" + balance);
    }

    // Deposit Money
    public void depositMoney(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        balance += amount;

        statement.add(
                "Deposited ₹" + amount +
                " on " + LocalDateTime.now());

        System.out.println("Transaction Successful");
        System.out.println("Amount Deposited : ₹" + amount);
        System.out.println("Available Balance : ₹" + balance);
    }

    // Withdraw Money
    public void withdrawMoney(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        if (amount <= balance) {

            balance -= amount;

            statement.add(
                    "Withdrawn ₹" + amount +
                    " on " + LocalDateTime.now());

            System.out.println("Please Collect Your Cash");
            System.out.println("Transaction Successful");
            System.out.println("Amount Withdrawn : ₹" + amount);
            System.out.println("Available Balance : ₹" + balance);

        } else {

            System.out.println("Insufficient Balance");
        }
    }

    // Mini Statement
    public void miniStatement() {

        System.out.println("\n===== MINI STATEMENT =====");

        if (statement.isEmpty()) {

            System.out.println("No Transactions Found");

        } else {

            for (String transaction : statement) {
                System.out.println(transaction);
            }
        }
    }

    // Change PIN
    public void changePin(int oldPin, int newPin) {

        if (pin == oldPin) {

            pin = newPin;

            System.out.println("PIN Changed Successfully");

        } else {

            System.out.println("Old PIN Is Incorrect");
        }
    }

    // Getter for PIN
    public int getPin() {
        return pin;
    }

    // Getter for Balance
    public double getBalance() {
        return balance;
    }

    // Setter for PIN (optional)
    public void setPin(int pin) {
        this.pin = pin;
    }

    // Setter for Balance (optional)
    public void setBalance(double balance) {
        this.balance = balance;
    }
}