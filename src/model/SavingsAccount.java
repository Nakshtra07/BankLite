package model;

public class SavingsAccount extends Account {

    public SavingsAccount(int accNo, String name, int pin, double balance) {
        super(accNo, name, pin, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount <= balance) {
            balance -= amount;
            transactions.add("[" + getTime() + "] Withdrawn: " + amount);
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}