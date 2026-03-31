package model;

public class CurrentAccount extends Account {

    public CurrentAccount(int accNo, String name, int pin, double balance) {
        super(accNo, name, pin, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount <= balance + 5000) {
            balance -= amount;
            transactions.add("[" + getTime() + "] Withdrawn: " + amount);
            System.out.println("Withdrawal successful (Overdraft).");
        } else {
            System.out.println("Limit exceeded.");
        }
    }
}