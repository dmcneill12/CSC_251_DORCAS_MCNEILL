//@Author: Dorcas McNeill
//@Date: 10/7/2026
//@Purpose: testing the bank account class

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



class BankAccountTest {

@Test
void testDepositPositiveAmount() {
    BankAccount account = new BankAccount();
    account.deposit(100);
    assertEquals(100, account.getBalance());
}

@Test
void testDepositZeroAmount() {
    BankAccount account = new BankAccount();
    account.deposit(0);
    assertEquals(0, account.getBalance());
}

@Test
void testWithdrawValidAmount() {
    BankAccount account = new BankAccount();
    account.deposit(200);
    account.withdraw(150);
    assertEquals(50, account.getBalance());
}

@Test
void testWithdrawOverdraft() {
    BankAccount account = new BankAccount();
    account.deposit(100);
    account.withdraw(150);
    assertEquals(100, account.getBalance());
}


@Test
void testWithdrawNegativeAmount() {
    BankAccount account = new BankAccount();
    account.deposit(100);
    account.withdraw(-50);
    assertEquals(100, account.getBalance());
}

}

