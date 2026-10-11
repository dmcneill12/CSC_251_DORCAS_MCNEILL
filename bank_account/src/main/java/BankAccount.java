//@Author: Dorcas McNeill
//@Date: 10/7/2026
//@Purpose: Simple bank account system

public class BankAccount {

//Store current bank account balance
private double balance = 0;

//Adds money to account if balance is positive
public void deposit(double amount) {
    if (amount > 0) {
        balance += amount;
    }
}

//Returns current account balance
public double getBalance() {
    return balance;
}

//Withdraws money from the account only when balance is positive & funds available
public void withdraw(double amount) {
    if (amount > 0 && amount <= balance) {
        balance -= amount;
    }
}











}