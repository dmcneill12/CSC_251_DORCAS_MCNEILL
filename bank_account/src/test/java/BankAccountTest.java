//@Author: Dorcas McNeill
//@Date: 10/7/2026
//@Purpose: testing the bank account class

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



class BankAccountTest {

//Deposit positive amount to bank account to update balance
@Test
void testDepositPositiveAmount() {
    BankAccount account = new BankAccount(); //Create new bank account
    account.deposit(100); //Deposit 100
    assertEquals(100, account.getBalance()); //Test that balance is 100
}

@Test
void testDepositZeroAmount() {
    BankAccount account = new BankAccount(); //Create new bank account
    account.deposit(0); //Deposit 0
    assertEquals(0, account.getBalance()); //Verify that balance is 0
}

@Test
void testWithdrawValidAmount() {
    BankAccount account = new BankAccount(); //Create new bank account
    account.deposit(200); //Deposit 200
    account.withdraw(150); //Withdraw 
    assertEquals(50, account.getBalance()); //Verify that balance is 50
}

@Test
void testWithdrawOverdraft() {
    BankAccount account = new BankAccount(); //Create new bank account
    account.deposit(100); //Deposit 100
    account.withdraw(150); //Withdraw 150
    assertEquals(100, account.getBalance()); //Verify that balance is 100
}


@Test
void testWithdrawNegativeAmount() {
    BankAccount account = new BankAccount(); //Create new bank account
    account.deposit(100); //Deposit 100
    account.withdraw(-50); //Withdraw -50
    assertEquals(100, account.getBalance()); //Verify that balance is 100
}

//Test multiple deposits and withdrawals
@Test
void testMultiTransactions(){
    BankAccount account = new BankAccount(); //Create new bank account

    //Make 2 deposits 
    account.deposit(100);
    account.deposit(200);
    //Make 2 withdrawals
    account.withdraw(50);
    account.withdraw(75);
    assertEquals(175, account.getBalance()); //Verify that balance is 175
}

//Test large deposits
@

}

