package service;

import java.util.*;
import model.*;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void setAccounts(List<Account> list) {
        accounts = new ArrayList<>(list);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo)
                return acc;
        }
        return null;
    }
}