package com.example.bankingapplication;

import java.util.HashMap;

public class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();

    public void createAccount(String name) {
        accounts.put(name, new Account(name));
    }

    public void deposit(String name, double amount) {
        if (accounts.containsKey(name)) {
            accounts.get(name).deposit(amount);
        }
    }

    public boolean withdraw(String name, double amount) {
        if (accounts.containsKey(name)) {
            return accounts.get(name).withdraw(amount);
        }
        return false;
    }

    public double getBalance(String name) {
        if (accounts.containsKey(name)) {
            return accounts.get(name).getBalance();
        }
        return 0.0;
    }
}
