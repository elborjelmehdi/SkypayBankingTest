package org.example.service;

import org.example.Model.Transaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Account implements AccountService{
    private int balance = 0;
    private final List<Transaction> transactions = new ArrayList<>();
    @Override
    public void deposit(int amount) {
        validateAmount(amount);
        balance += amount;
        transactions.add(new Transaction(LocalDate.now(), amount, balance));
    }

    @Override
    public void withdraw(int amount) {
        validateAmount(amount);
        balance -= amount;
        transactions.add(new Transaction(LocalDate.now(), -amount, balance));
    }

    @Override
    public void printStatement() {
        System.out.println("Date || Amount || Balance");

        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            System.out.println(
                    t.getDate() + " || " +
                            t.getAmount() + " || " +
                            t.getBalance()
            );
        }
    }
    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount is negative");
        }
    }
}
