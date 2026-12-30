package com.koda;

public class BankAccount {
    private long balance;

    public BankAccount(long initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("balance cannot be negative");
        }

        this.balance = initialBalance;
    }

    public boolean deposit(long amount) {
        if (amount < 0) {
            return false;
        }

        this.balance += amount;

        return true;
    }

    public boolean withdraw(long amount) {
        if (amount < 0) {
            return false;
        }

        if (amount > this.balance) {
            return false;
        }

        this.balance -= amount;

        return true;
    }

    public long getBalance() {
        return this.balance;
    }

}
