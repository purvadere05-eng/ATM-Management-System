package com.project;

import java.sql.ResultSet;
import java.util.Scanner;

public class ATMManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        System.out.println("=================================");
        System.out.println("         WELCOME TO ATM");
        System.out.println("=================================");

        try {

            // Login
            System.out.print("Enter PIN : ");
            int enteredPin = sc.nextInt();

            ResultSet rs = dao.login(enteredPin);

            ATM atm = null;

            if (rs.next()) {

                double balance = rs.getDouble("balance");
                String accountType = rs.getString("account_type");

                atm = new ATM(enteredPin, balance, accountType);

                System.out.println("\nLogin Successful");
                atm.showAccountType();

            } else {

                System.out.println("Invalid PIN");
                sc.close();
                return;
            }

            int choice;

            do {

                System.out.println("\n========== ATM MENU ==========");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Mini Statement");
                System.out.println("5. Change PIN");
                System.out.println("6. Exit");

                System.out.print("Enter Your Choice : ");
                choice = sc.nextInt();

                switch (choice) {

                case 1:

                    atm.checkBalance();
                    break;

                case 2:

                    System.out.print("Enter Amount To Deposit : ₹");
                    double depositAmount = sc.nextDouble();

                    atm.depositMoney(depositAmount);

                    dao.updateBalance(
                            atm.getBalance(),
                            atm.getPin());

                    break;

                case 3:

                    System.out.print("Enter Amount To Withdraw : ₹");
                    double withdrawAmount = sc.nextDouble();

                    atm.withdrawMoney(withdrawAmount);

                    dao.updateBalance(
                            atm.getBalance(),
                            atm.getPin());

                    break;

                case 4:

                    atm.miniStatement();
                    break;

                case 5:

                    System.out.print("Enter Old PIN : ");
                    int oldPin = sc.nextInt();

                    System.out.print("Enter New PIN : ");
                    int newPin = sc.nextInt();

                    atm.changePin(oldPin, newPin);
                    dao.changePin(oldPin, newPin);

                    break;

                case 6:

                    System.out.println("\n=================================");
                    System.out.println("Thank You For Banking With Us");
                    System.out.println("Please Collect Your Card");
                    System.out.println("=================================");
                    break;

                default:

                    System.out.println("Invalid Choice");
                }

            } while (choice != 6);

        } catch (Exception e) {

            e.printStackTrace();
        }

        sc.close();
    }
}