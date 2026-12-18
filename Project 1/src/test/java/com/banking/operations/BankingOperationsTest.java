
package com.banking.operations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.banking.model.*;

class BankingOperationsTest {

    private BankingOperations bos;
    private Connection conn;
    private PreparedStatement ps;
    private Statement statement;
    private ResultSet rs;

    @BeforeEach
    void setUp() throws SQLException {
        conn = mock(Connection.class);
        ps = mock(PreparedStatement.class);
        statement = mock(Statement.class);
        rs = mock(ResultSet.class);

        bos = new BankingOperations(conn);
    }

    // Customer tests

    @Test
    void testSendCustomerToDatabase() throws SQLException {
        Customer customer = new Customer("John", "john@email.com", "1234567890", 100);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        assertDoesNotThrow(() -> bos.sendToDatabase(customer));

        verify(ps).setString(1, "John");
        verify(ps).setString(2, "john@email.com");
        verify(ps).setString(3, "1234567890");
        verify(ps).setInt(4, 100);
        verify(ps).executeUpdate();
    }

    @Test
    void testSendCustomerToDatabaseFailure() throws SQLException {
        Customer customer = new Customer("John", "john@email.com", "1234567890", 100);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(0);

        assertThrows(SQLException.class, () -> bos.sendToDatabase(customer));
    }

    @Test
    void testGetAllCustomers() throws SQLException {
        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(true, false);

        when(rs.getInt("customer_id")).thenReturn(100);
        when(rs.getString("customer_name")).thenReturn("John");
        when(rs.getString("email")).thenReturn("john@email.com");
        when(rs.getString("phone")).thenReturn("1234567890");

        List<Customer> customers = bos.getAllCustomers();

        assertEquals(1, customers.size());
        assertEquals(100, customers.get(0).getId());
        assertEquals("John", customers.get(0).getName());
        assertEquals("john@email.com", customers.get(0).getEmail());
        assertEquals("1234567890", customers.get(0).getNumber());
    }

    @Test
    void testGetAllCustomersEmpty() throws SQLException {
        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(false);

        List<Customer> customers = bos.getAllCustomers();

        assertTrue(customers.isEmpty());
    }

    @Test
    void testGetAllCustomersSQLException() throws SQLException {
        when(conn.createStatement()).thenThrow(new SQLException("Database error"));

        List<Customer> customers = bos.getAllCustomers();

        assertTrue(customers.isEmpty());
    }

    @Test
    void testUpdateCustomerInDatabase() throws SQLException {
        Customer customer = new Customer("John", "john@email.com", "1234567890", 100);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        assertDoesNotThrow(() -> bos.updateCustomerInDatabase(customer));

        verify(ps).setString(1, "John");
        verify(ps).setString(2, "john@email.com");
        verify(ps).setString(3, "1234567890");
        verify(ps).setInt(4, 100);
    }

    @Test
    void testUpdateCustomerFailure() throws SQLException {
        Customer customer = new Customer("John", "john@email.com", "1234567890", 100);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(0);

        assertThrows(SQLException.class, () -> bos.updateCustomerInDatabase(customer));
    }

    // Account tests

    @Test
    void testSendAccountToDatabase() throws SQLException {
        Account account = new Account(100, "Current", 12345, new BigDecimal("500.00"));

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        assertDoesNotThrow(() -> bos.sendToDatabase(account));

        verify(ps).setInt(1, 100);
        verify(ps).setString(2, "Current");
        verify(ps).setInt(3, 12345);
        verify(ps).setBigDecimal(4, new BigDecimal("500.00"));
        verify(ps).setDate(eq(5), any(java.sql.Date.class));
    }

    @Test
    void testSendAccountToDatabaseFailure() throws SQLException {
        Account account = new Account(100, "Current", 12345, new BigDecimal("500.00"));

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(0);

        assertThrows(SQLException.class, () -> bos.sendToDatabase(account));
    }

    @Test
    void testGetAllAccounts() throws SQLException {
        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(true, false);

        when(rs.getString("account_type")).thenReturn("Current");
        when(rs.getInt("customer_id")).thenReturn(100);
        when(rs.getInt("account_number")).thenReturn(12345);
        when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("500.00"));

        List<Account> accounts = bos.getAllAccounts();

        assertEquals(1, accounts.size());
        assertEquals(100, accounts.get(0).getId());
        assertEquals("Current", accounts.get(0).getAccountType());
        assertEquals(12345, accounts.get(0).getAccountNumber());
        assertEquals(new BigDecimal("500.00"), accounts.get(0).getBalance());
    }

    @Test
    void testGetAllAccountsEmpty() throws SQLException {
        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(false);

        List<Account> accounts = bos.getAllAccounts();

        assertTrue(accounts.isEmpty());
    }

    @Test
    void testGetAllAccountsInvalidType() throws SQLException {
        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(true);

        when(rs.getString("account_type")).thenReturn("Invalid");

        List<Account> accounts = bos.getAllAccounts();

        assertTrue(accounts.isEmpty());
    }

    @Test
    void testUpdateAccountInDatabase() throws SQLException {
        Account account = new Account(100, "Savings", 12345, new BigDecimal("750.00"));

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        assertDoesNotThrow(() -> bos.updateAccountInDatabase(account));

        verify(ps).setString(1, "Savings");
        verify(ps).setInt(2, 12345);
        verify(ps).setBigDecimal(3, new BigDecimal("750.00"));
        verify(ps).setInt(4, 100);
    }

    @Test
    void testUpdateAccountFailure() throws SQLException {
        Account account = new Account(100, "Savings", 12345, new BigDecimal("750.00"));

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(0);

        assertThrows(SQLException.class, () -> bos.updateAccountInDatabase(account));
    }

    // Transaction tests

    @Test
    void testSendTransactionToDatabase() throws SQLException {
        UUID reference = UUID.randomUUID();
        Transaction transaction = new Transaction(12345, "DEPOSIT", new BigDecimal("100.00"), reference);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        assertDoesNotThrow(() -> bos.sendToDatabase(transaction));

        verify(ps).setInt(1, transaction.getTransactionId());
        verify(ps).setInt(2, 12345);
        verify(ps).setString(3, "DEPOSIT");
        verify(ps).setBigDecimal(4, new BigDecimal("100.00"));
        verify(ps).setString(5, reference.toString());
        verify(ps).setTimestamp(eq(6), any(Timestamp.class));
    }

    @Test
    void testSendTransactionWithNullReference() throws SQLException {
        Transaction transaction = new Transaction(12345, "DEPOSIT", new BigDecimal("100.00"), null);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        assertDoesNotThrow(() -> bos.sendToDatabase(transaction));

        verify(ps).setNull(5, Types.VARCHAR);
    }

    @Test
    void testSendTransactionFailure() throws SQLException {
        Transaction transaction = new Transaction(12345, "DEPOSIT", new BigDecimal("100.00"));

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(0);

        assertThrows(SQLException.class, () -> bos.sendToDatabase(transaction));
    }

    @Test
    void testGetAllTransactions() throws SQLException {
        UUID reference = UUID.randomUUID();

        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(true, false);

        when(rs.getInt("transaction_id")).thenReturn(1);
        when(rs.getInt("account_number")).thenReturn(12345);
        when(rs.getString("customer_name")).thenReturn("John");
        when(rs.getString("transaction_type")).thenReturn("DEPOSIT");
        when(rs.getBigDecimal("amount")).thenReturn(new BigDecimal("100.00"));
        when(rs.getString("transaction_reference")).thenReturn(reference.toString());
        when(rs.getTimestamp("transaction_date")).thenReturn(Timestamp.valueOf("2026-12-16 07:00:00"));

        List<Transaction> transactions = bos.getAllTransactions();

        assertEquals(1, transactions.size());
        assertEquals(1, transactions.get(0).getTransactionId());
        assertEquals(12345, transactions.get(0).getAccountNumber());
        assertEquals("John", transactions.get(0).getCustomerName());
        assertEquals("DEPOSIT", transactions.get(0).getTransactionType());
        assertEquals(new BigDecimal("100.00"), transactions.get(0).getAmount());
        assertEquals(reference, transactions.get(0).getTransactionReference());
    }

    @Test
    void testGetAllTransactionsWithNullReference() throws SQLException {
        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(true, false);

        when(rs.getInt("transaction_id")).thenReturn(1);
        when(rs.getInt("account_number")).thenReturn(12345);
        when(rs.getString("customer_name")).thenReturn("John");
        when(rs.getString("transaction_type")).thenReturn("DEPOSIT");
        when(rs.getBigDecimal("amount")).thenReturn(new BigDecimal("100.00"));
        when(rs.getString("transaction_reference")).thenReturn(null);

        List<Transaction> transactions = bos.getAllTransactions();

        assertEquals(1, transactions.size());
        assertNull(transactions.get(0).getTransactionReference());
    }

    @Test
    void testGetAllTransactionsEmpty() throws SQLException {
        when(conn.createStatement()).thenReturn(statement);
        when(statement.executeQuery(anyString())).thenReturn(rs);
        when(rs.next()).thenReturn(false);

        List<Transaction> transactions = bos.getAllTransactions();

        assertTrue(transactions.isEmpty());
    }

    @Test
    void testGetAllTransactionsSQLException() throws SQLException {
        when(conn.createStatement()).thenThrow(new SQLException("Database error"));

        List<Transaction> transactions = bos.getAllTransactions();

        assertTrue(transactions.isEmpty());
    }

    @Test
    void testUpdateTransactionInDatabase() throws SQLException {
        UUID reference = UUID.randomUUID();
        Transaction transaction = new Transaction(12345, "WITHDRAWAL", new BigDecimal("50.00"), reference);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        assertDoesNotThrow(() -> bos.updateTransactionInDatabase(transaction));

        verify(ps).setInt(1, 12345);
        verify(ps).setString(2, "WITHDRAWAL");
        verify(ps).setBigDecimal(3, new BigDecimal("50.00"));
        verify(ps).setString(4, reference.toString());
        verify(ps).setInt(5, transaction.getTransactionId());
    }

    @Test
    void testUpdateTransactionFailure() throws SQLException {
        UUID reference = UUID.randomUUID();
        Transaction transaction = new Transaction(12345, "WITHDRAWAL", new BigDecimal("50.00"), reference);

        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(0);

        assertThrows(SQLException.class, () -> bos.updateTransactionInDatabase(transaction));
    }
}
