package com.example.bankingapplication;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DashboardController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField amountField;
    @FXML
    private TextArea outputArea;

    private Bank bank = new Bank();

    public void createAccount() {
        String name = nameField.getText().trim();
        if (!name.isEmpty()) {
            bank.createAccount(name);
            outputArea.appendText("Account created for " + name + "\n");
        } else {
            outputArea.appendText("Please enter a valid name.\n");
        }
    }

    public void deposit() {
        String name = nameField.getText().trim();
        double amount = getAmount();
        if (amount <= 0) return;

        bank.deposit(name, amount);
        outputArea.appendText("Deposited $" + amount + " to " + name + "\n");
    }

    public void withdraw() {
        String name = nameField.getText().trim();
        double amount = getAmount();
        if (amount <= 0) return;

        boolean success = bank.withdraw(name, amount);
        if (success) {
            outputArea.appendText("Withdrew $" + amount + " from " + name + "\n");
        } else {
            outputArea.appendText("Insufficient funds or account not found.\n");
        }
    }

    public void checkBalance() {
        String name = nameField.getText().trim();
        double balance = bank.getBalance(name);

        if (balance == 0 && !bankExists(name)) {
            outputArea.appendText("Account not found: " + name + "\n");
            return;
        }
        outputArea.appendText("Balance for " + name + ": $" + balance + "\n");
    }

    private boolean bankExists(String name) {
        return bank.getBalance(name)>0 || bank.getBalance(name)==0;
    }

    @FXML
    public void exitApp() {
        Platform.exit();
    }


    private double getAmount() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            if (amount <= 0) throw new NumberFormatException();
            return amount;
        } catch (NumberFormatException e) {
            outputArea.appendText("Enter a valid positive number for amount.\n");
            return -1;
        }
    }
}

