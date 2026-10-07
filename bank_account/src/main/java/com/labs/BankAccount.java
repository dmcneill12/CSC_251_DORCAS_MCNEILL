package com.labs;
//@Author: Dorcas McNeill
//@Date: 1-/7/2026
//@Purpose:   

public class BankAccount {


private double balance = 0;

public void deposit(double amount) {
    if (amount > 0) {
        balance += amount;
    }
}

public double getBalance() {
    return balance;
}

public void withdraw(double amount) {
    if (amount > 0 && amount <= balance) {
        balance -= amount;
    }
}











}