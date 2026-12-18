
package com.banking;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.banking.model.*;
import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;

class BankOperationsTest {

    private BankOperations bankOperations;
    private BankingOperations bos;
    private InputUtility iu;
    private Connection conn;

    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        bankOperations = new BankOperations();

        bos = mock(BankingOperations.class);
        iu = mock(InputUtility.class);
        conn = mock(Connection.class);

        // Inject mocks into BankOperations
        bankOperations.bos = bos;
        bankOperations.iu = iu;
        bos.conn = conn;

        // Capture console output
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // createCustomer()

    @Test
    void testCreateCustomer() throws SQLException {
        when(iu.stringInput()).thenReturn("John");
        when(iu.emailInput()).thenReturn("john@gmail.com");
        when(iu.phoneInput()).thenReturn("1234567890");

        bankOperations.createCustomer();

        verify(bos).sendToDatabase(any(Customer.class));
        verify(conn).setAutoCommit(false);
        verify(conn).commit();
        verify(conn).setAutoCommit(true);
    }

    // createAccount()

    @Test
    void testCreateCurrentAccount() throws SQLException {
        Customer customer = new Customer("John", "john@gmail.com", "1234567890", 100);

        when(iu.intInput()).thenReturn(100, 1);
        when(bos.getAllCustomers()).thenReturn(List.of(customer));

        bankOperations.createAccount();

        verify(bos).sendToDatabase(any(Account.class));
        verify(conn).commit();
    }

    @Test
    void testCreateSavingsAccount() throws SQLException {
        Customer customer = new Customer("John", "john@gmail.com", "1234567890", 100);

        when(iu.intInput()).thenReturn(100, 2);
        when(bos.getAllCustomers()).thenReturn(List.of(customer));

        bankOperations.createAccount();

        verify(bos).sendToDatabase(any(Account.class));
        verify(conn).commit();
    }

    @Test
    void testCreateAccountWithInvalidCustomerId() throws SQLException {
        when(iu.intInput()).thenReturn(999);
        when(bos.getAllCustomers()).thenReturn(new ArrayList<>());

        bankOperations.createAccount();

        verify(bos, never()).sendToDatabase(any(Account.class));
        verify(conn, never()).commit();
    }

    // viewCustomerDetails()

    @Test
    void testViewCustomerDetails() {
        Customer customer = new Customer("John", "john@gmail.com", "1234567890", 100);

        when(iu.intInput()).thenReturn(100);
        when(bos.getAllCustomers()).thenReturn(List.of(customer));

        bankOperations.viewCustomerDetails();

        assertTrue(output.toString().contains("John"));
    }

    @Test
    void testViewCustomerDetailsWithInvalidId() {
        when(iu.intInput()).thenReturn(999);
        when(bos.getAllCustomers()).thenReturn(new ArrayList<>());

        bankOperations.viewCustomerDetails();

        assertTrue(output.toString().contains("doesn't match a customer"));
    }

    // depositMoney()

    @Test
    void testDepositMoney() throws SQLException {
        Account account = new Account(100, "Current", 12345, new BigDecimal("500.00"));

        when(iu.intInput()).thenReturn(12345);
        when(iu.BigDecimalInput()).thenReturn(new BigDecimal("100.00"));
        when(bos.getAllAccounts()).thenReturn(List.of(account));

        bankOperations.depositMoney();

        assertEquals(new BigDecimal("600.00"), account.getBalance());

        verify(bos).updateAccountInDatabase(account);
        verify(bos).sendToDatabase(any(Transaction.class));
        verify(conn).commit();
    }

    @Test
    void testDepositMoneyWithInvalidAmount() throws SQLException {
        when(iu.intInput()).thenReturn(12345);
        when(iu.BigDecimalInput()).thenReturn(BigDecimal.ZERO);
        when(bos.getAllAccounts()).thenReturn(new ArrayList<>());

        bankOperations.depositMoney();

        verify(bos, never()).updateAccountInDatabase(any(Account.class));
        verify(conn, never()).commit();
    }

    @Test
    void testDepositMoneyWithInvalidAccount() throws SQLException {
        when(iu.intInput()).thenReturn(99999);
        when(iu.BigDecimalInput()).thenReturn(new BigDecimal("100.00"));
        when(bos.getAllAccounts()).thenReturn(new ArrayList<>());

        bankOperations.depositMoney();

        verify(bos, never()).sendToDatabase(any(Transaction.class));
        verify(conn, never()).commit();
    }

    // withdrawMoney()

    @Test
    void testWithdrawMoney() throws SQLException {
        Account account = new Account(100, "Current", 12345, new BigDecimal("500.00"));

        when(iu.intInput()).thenReturn(12345);
        when(iu.BigDecimalInput()).thenReturn(new BigDecimal("100.00"));
        when(bos.getAllAccounts()).thenReturn(List.of(account));

        bankOperations.withdrawMoney();

        assertEquals(new BigDecimal("400.00"), account.getBalance());

        verify(bos).updateAccountInDatabase(account);
        verify(bos).sendToDatabase(any(Transaction.class));
        verify(conn).commit();
    }

    @Test
    void testWithdrawMoneyWithInsufficientBalance() throws SQLException {
        Account account = new Account(100, "Current", 12345, new BigDecimal("50.00"));

        when(iu.intInput()).thenReturn(12345);
        when(iu.BigDecimalInput()).thenReturn(new BigDecimal("100.00"));
        when(bos.getAllAccounts()).thenReturn(List.of(account));

        bankOperations.withdrawMoney();

        assertEquals(new BigDecimal("50.00"), account.getBalance());

        verify(bos, never()).sendToDatabase(any(Transaction.class));
        verify(conn, never()).commit();
    }

    // checkAccountBalance()

    @Test
    void testCheckAccountBalance() {
        Account account = new Account(100, "Current", 12345, new BigDecimal("500.00"));

        when(iu.intInput()).thenReturn(12345);
        when(bos.getAllAccounts()).thenReturn(List.of(account));

        bankOperations.checkAccountBalance();

        assertTrue(output.toString().contains("500.00"));
    }

    @Test
    void testCheckAccountBalanceWithInvalidAccount() {
        when(iu.intInput()).thenReturn(99999);
        when(bos.getAllAccounts()).thenReturn(new ArrayList<>());

        bankOperations.checkAccountBalance();

        assertTrue(output.toString().contains("doesn't exist"));
    }

    // transferMoney()

    @Test
    void testTransferMoney() throws SQLException {
        Account source = new Account(100, "Current", 11111, new BigDecimal("500.00"));
        Account destination = new Account(200, "Savings", 22222, new BigDecimal("200.00"));

        when(iu.intInput()).thenReturn(11111, 22222);
        when(iu.BigDecimalInput()).thenReturn(new BigDecimal("100.00"));
        when(bos.getAllAccounts()).thenReturn(List.of(source, destination));

        bankOperations.transferMoney();

        assertEquals(new BigDecimal("400.00"), source.getBalance());
        assertEquals(new BigDecimal("300.00"), destination.getBalance());

        verify(bos, times(2)).updateAccountInDatabase(any(Account.class));
        verify(bos, times(2)).sendToDatabase(any(Transaction.class));
        verify(conn).commit();
    }

    @Test
    void testTransferMoneyBetweenSameAccount() throws SQLException {
        when(iu.intInput()).thenReturn(11111, 11111);
        when(iu.BigDecimalInput()).thenReturn(new BigDecimal("100.00"));

        bankOperations.transferMoney();

        verify(bos, never()).getAllAccounts();
        verify(conn, never()).commit();
    }

    @Test
    void testTransferMoneyWithInsufficientBalance() throws SQLException {
        Account source = new Account(100, "Current", 11111, new BigDecimal("50.00"));
        Account destination = new Account(200, "Savings", 22222, new BigDecimal("200.00"));

        when(iu.intInput()).thenReturn(11111, 22222);
        when(iu.BigDecimalInput()).thenReturn(new BigDecimal("100.00"));
        when(bos.getAllAccounts()).thenReturn(List.of(source, destination));

        bankOperations.transferMoney();

        assertEquals(new BigDecimal("50.00"), source.getBalance());
        assertEquals(new BigDecimal("200.00"), destination.getBalance());

        verify(conn, never()).commit();
        verify(bos, never()).sendToDatabase(any(Transaction.class));
    }

    // viewTransactionHistory()

    @Test
    void testViewTransactionHistoryWithNoTransactions() {
        when(iu.intInput()).thenReturn(12345);
        when(bos.getAllTransactions()).thenReturn(new ArrayList<>());

        bankOperations.viewTransactionHistory();

        assertTrue(output.toString().contains("doesn't have any transactions"));
    }

    @Test
    void testViewTransactionHistoryWithTransactions() {
        Transaction transaction = new Transaction(
                12345, "DEPOSIT", new BigDecimal("100.00"));

        transaction.setCustomerName("John");
        transaction.setTransactionDate(
                Timestamp.valueOf("2026-12-16 10:00:00"));

        when(iu.intInput()).thenReturn(12345);
        when(bos.getAllTransactions()).thenReturn(List.of(transaction));

        bankOperations.viewTransactionHistory();

        assertTrue(output.toString().contains("John"));
        assertTrue(output.toString().contains("100.00"));
    }
}
