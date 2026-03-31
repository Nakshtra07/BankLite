package main;

import java.util.*;
import model.*;
import service.*;
import util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        bank.setAccounts(FileUtil.loadAccounts());

        while (true) {
            try {
                System.out.println("\n===== BankLite =====");
                System.out.println("1. Create Account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Check Balance");
                System.out.println("5. Transaction History");
                System.out.println("6. Exit");

                int choice = sc.nextInt();

                int accNo;
                Account acc;

                switch (choice) {

                    case 1:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Set PIN: ");
                        int pin = sc.nextInt();

                        System.out.print("Enter Initial Balance: ");
                        double bal = sc.nextDouble();

                        System.out.print("1. Savings  2. Current: ");
                        int type = sc.nextInt();

                        if (type == 1)
                            bank.addAccount(new SavingsAccount(accNo, name, pin, bal));
                        else
                            bank.addAccount(new CurrentAccount(accNo, name, pin, bal));

                        System.out.println("Account created!");
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        acc = bank.findAccount(accNo);

                        if (acc != null) {
                            System.out.print("Enter PIN: ");
                            if (!acc.validatePin(sc.nextInt())) {
                                System.out.println("Wrong PIN!");
                                break;
                            }

                            System.out.print("Enter amount: ");
                            acc.deposit(sc.nextDouble());
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        acc = bank.findAccount(accNo);

                        if (acc != null) {
                            System.out.print("Enter PIN: ");
                            if (!acc.validatePin(sc.nextInt())) {
                                System.out.println("Wrong PIN!");
                                break;
                            }

                            System.out.print("Enter amount: ");
                            acc.withdraw(sc.nextDouble());
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        acc = bank.findAccount(accNo);

                        if (acc != null) {
                            System.out.print("Enter PIN: ");
                            if (!acc.validatePin(sc.nextInt())) {
                                System.out.println("Wrong PIN!");
                                break;
                            }

                            System.out.println("Balance: " + acc.getBalance());
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        acc = bank.findAccount(accNo);

                        if (acc != null) {
                            acc.showTransactions();
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 6:
                        FileUtil.saveAccounts(bank.getAccounts());
                        System.out.println("Saved. Exiting...");
                        System.exit(0);
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Try again.");
                sc.nextLine(); // clear buffer
            }
        }
    }
}