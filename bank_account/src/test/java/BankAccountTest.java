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
}  //Initial test failed because BankAccount class and deposit method did not exist yet. 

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
//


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
@Test
void testLargeAmount(){
    BankAccount account = new BankAccount(); //Create new bank account
    account.deposit(1000000); //Deposit 1,000,000
    assertEquals(1000000, account.getBalance()); //Verify that balance is 1,000,000
}

//Test withdraw exact amount
@Test
void testWithdrawExactAmount(){
    BankAccount account = new BankAccount(); //Create new bank account
    account.deposit(100); //Deposit 100
    account.withdraw(100); //Withdraw 100
    assertEquals(0, account.getBalance()); //Verify that balance is 0
}


// The test that fail is dependent on which part of the logic is incorrect.
//Ex. If withdrawl limits or neg amounts are not handled correctly, withdrawal related tests would fail. This isolates the issue to a specific part of the code.

//TDD makes fixing bugs easier by catching problems early and it also isolates the exact point of failure.

//Test transfering funds between accounts
@Test
void testTransferTo(){
    BankAccount account1 = new BankAccount(); //Create new bank account
    BankAccount account2 = new BankAccount(); //Create new bank account
    account1.deposit(100); //Deposit 100
    account1.transferTo(account2, 50); //Transfer 50 from account1 to account2
    assertEquals(50, account1.getBalance()); //Verify that balance is 50
    assertEquals(50, account2.getBalance()); //Verify that balance is 50
}


// 1. Writing tests clarifies requirements by making you understand the expected outcome before implementing the code. 
// It shifts focus from just writing code to understanding the problem and designing a solution.

//2. The errors which a manual check might missed were edge cases and unexpected scenarios such as negative deposits/withdrawals, depositing zero amounts, or transferring funds to a non-existent account etc.

//3. TDD improves software reliability by allowing code to be tested in isolation, ensuring that each component works as expected before integrating it into the program.

//4. TDD is not ideal when working with projects when requirements are unclear and/or where requirements are frequently changing.
}

