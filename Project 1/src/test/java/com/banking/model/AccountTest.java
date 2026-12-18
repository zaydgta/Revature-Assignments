
package com.banking.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class AccountTest {

    // Tests default constructor
    @Test
    public void testDefaultConstructor() {
        Account account = new Account();

        assertNotNull(account);
        assertEquals(0, account.getId());
        assertNull(account.getAccountType());
        assertTrue(account.getAccountNumber() >= 0 && account.getAccountNumber() < 500000);
        assertEquals(0, BigDecimal.ZERO.compareTo(account.getBalance()));
    }

    // Tests constructor with ID and account type
    @Test
    public void testAccountConstructor() {
        Account account = new Account(101, "SAVINGS");

        assertEquals(101, account.getId());
        assertEquals("SAVINGS", account.getAccountType());
        assertTrue(account.getAccountNumber() >= 0 && account.getAccountNumber() < 500000);
        assertEquals(0, BigDecimal.ZERO.compareTo(account.getBalance()));
    }

    // Tests constructor with all arguments
    @Test
    public void testAccountConstructorWithAllArguments() {
        BigDecimal balance = new BigDecimal("500.00");

        Account account = new Account(102, "CURRENT", 123456, balance);

        assertEquals(102, account.getId());
        assertEquals("CURRENT", account.getAccountType());
        assertEquals(123456, account.getAccountNumber());
        assertEquals(0, balance.compareTo(account.getBalance()));
    }

    // Tests ID and account type getters/setters
    @Test
    public void testAccountDetails() {
        Account account = new Account();

        account.setId(103);
        account.setAccountType("SAVINGS");

        assertEquals(103, account.getId());
        assertEquals("SAVINGS", account.getAccountType());
    }

    // Tests account number and balance getters/setters
    @Test
    public void testAccountNumberAndBalance() {
        Account account = new Account();

        account.setAccountNumber(123456);
        account.setBalance(new BigDecimal("750.00"));

        assertEquals(123456, account.getAccountNumber());
        assertEquals(0, new BigDecimal("750.00").compareTo(account.getBalance()));
    }

    // Tests null values
    @Test
    public void testNullValues() {
        Account account = new Account();

        account.setAccountType(null);
        account.setBalance(null);

        assertNull(account.getAccountType());
        assertNull(account.getBalance());
    }

    // Tests deposit
    @Test
    public void testDeposit() {
        Account account = new Account();

        account.deposit(new BigDecimal("250.00"));

        assertEquals(0, new BigDecimal("250.00").compareTo(account.getBalance()));
    }

    // Tests multiple deposits
    @Test
    public void testMultipleDeposits() {
        Account account = new Account();

        account.deposit(new BigDecimal("100.00"));
        account.deposit(new BigDecimal("200.00"));
        account.deposit(new BigDecimal("50.00"));

        assertEquals(0, new BigDecimal("350.00").compareTo(account.getBalance()));
    }

    // Tests zero deposit
    @Test
    public void testZeroDeposit() {
        Account account = new Account();

        account.deposit(BigDecimal.ZERO);

        assertEquals(0, BigDecimal.ZERO.compareTo(account.getBalance()));
    }

    // Tests withdrawal
    @Test
    public void testWithdraw() throws Exception {
        Account account = new Account();

        account.deposit(new BigDecimal("500.00"));
        account.withdraw(new BigDecimal("200.00"));

        assertEquals(0, new BigDecimal("300.00").compareTo(account.getBalance()));
    }

    // Tests withdrawal of entire balance
    @Test
    public void testWithdrawEntireBalance() throws Exception {
        Account account = new Account();

        account.deposit(new BigDecimal("500.00"));
        account.withdraw(new BigDecimal("500.00"));

        assertEquals(0, BigDecimal.ZERO.compareTo(account.getBalance()));
    }

    // Tests withdrawal exceeding current balance
    @Test
    public void testWithdrawExceedingBalance() throws Exception {
        Account account = new Account();

        account.deposit(new BigDecimal("100.00"));
        account.withdraw(new BigDecimal("200.00"));

        assertEquals(0, new BigDecimal("-100.00").compareTo(account.getBalance()));
    }

    // Tests accountInfo() console output
    @Test
    public void testAccountInfo() {
        Account account = new Account(101, "SAVINGS", 123456, BigDecimal.ZERO);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            account.accountInfo();
        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString();

        assertTrue(result.contains("101"));
        assertTrue(result.contains("SAVINGS"));
        assertTrue(result.contains("123456"));
    }

    // Tests balanceInfo() console output
    @Test
    public void testBalanceInfo() {
        Account account = new Account();
        account.setBalance(new BigDecimal("450.00"));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            account.balanceInfo();
        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString();

        assertTrue(result.contains("450.00"));
        assertTrue(result.contains("Current balance is:"));
    }
}
