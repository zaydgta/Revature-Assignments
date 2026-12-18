
package com.banking.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.UUID;

import org.junit.jupiter.api.Test;

public class TransactionTest {

    // Tests default constructor
    @Test
    public void testDefaultConstructor() {

        Transaction transaction = new Transaction();

        assertNotNull(transaction);
        assertEquals(0, transaction.getTransactionId());
        assertEquals(0, transaction.getAccountNumber());
        assertNull(transaction.getCustomerName());
        assertNull(transaction.getTransactionType());
        assertNull(transaction.getAmount());
        assertNull(transaction.getTransactionReference());
        assertNull(transaction.getTransactionDate());
    }

    // Tests constructor with existing UUID
    @Test
    public void testTransactionConstructorWithUUID() {

        UUID reference = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("250.00");

        Transaction transaction = new Transaction(
                1001,
                "DEPOSIT",
                amount,
                reference
        );

        assertEquals(1001, transaction.getAccountNumber());
        assertEquals("DEPOSIT", transaction.getTransactionType());
        assertEquals(0, amount.compareTo(transaction.getAmount()));
        assertEquals(reference, transaction.getTransactionReference());
    }

    // Tests constructor with automatically generated UUID
    @Test
    public void testTransactionConstructorWithoutUUID() {

        BigDecimal amount = new BigDecimal("500.00");

        Transaction transaction = new Transaction(
                1002,
                "WITHDRAWAL",
                amount
        );

        assertEquals(1002, transaction.getAccountNumber());
        assertEquals("WITHDRAWAL", transaction.getTransactionType());
        assertEquals(0, amount.compareTo(transaction.getAmount()));
        assertNotNull(transaction.getTransactionReference());
    }

    // Tests UUID uniqueness
    @Test
    public void testGeneratedUUIDUniqueness() {

        Transaction transaction1 = new Transaction(
                1001, "DEPOSIT", new BigDecimal("100.00"));

        Transaction transaction2 = new Transaction(
                1001, "DEPOSIT", new BigDecimal("100.00"));

        assertNotEquals(
                transaction1.getTransactionReference(),
                transaction2.getTransactionReference()
        );
    }

    // Tests transaction ID, account number, and customer name getters/setters
    @Test
    public void testTransactionDetails() {

        Transaction transaction = new Transaction();

        transaction.setTransactionId(10);
        transaction.setAccountNumber(1001);
        transaction.setCustomerName("Zayd");

        assertEquals(10, transaction.getTransactionId());
        assertEquals(1001, transaction.getAccountNumber());
        assertEquals("Zayd", transaction.getCustomerName());
    }

    // Tests transaction type and amount getters/setters
    @Test
    public void testTransactionTypeAndAmount() {

        Transaction transaction = new Transaction();

        transaction.setTransactionType("DEPOSIT");
        transaction.setAmount(new BigDecimal("750.00"));

        assertEquals("DEPOSIT", transaction.getTransactionType());
        assertEquals(0, new BigDecimal("750.00").compareTo(transaction.getAmount()));
    }

    // Tests transaction reference and date getters/setters
    @Test
    public void testTransactionReferenceAndDate() {

        Transaction transaction = new Transaction();

        UUID reference = UUID.randomUUID();
        Timestamp date = Timestamp.valueOf("2026-12-16 10:30:00");

        transaction.setTransactionReference(reference);
        transaction.setTransactionDate(date);

        assertEquals(reference, transaction.getTransactionReference());
        assertEquals(date, transaction.getTransactionDate());
    }

    // Tests null values
    @Test
    public void testNullValues() {

        Transaction transaction = new Transaction();

        transaction.setCustomerName(null);
        transaction.setTransactionType(null);
        transaction.setAmount(null);
        transaction.setTransactionReference(null);
        transaction.setTransactionDate(null);

        assertNull(transaction.getCustomerName());
        assertNull(transaction.getTransactionType());
        assertNull(transaction.getAmount());
        assertNull(transaction.getTransactionReference());
        assertNull(transaction.getTransactionDate());
    }

    // Tests zero and negative transaction amounts
    @Test
    public void testZeroAndNegativeAmounts() {

        Transaction transaction = new Transaction();

        transaction.setAmount(BigDecimal.ZERO);
        assertEquals(0, BigDecimal.ZERO.compareTo(transaction.getAmount()));

        transaction.setAmount(new BigDecimal("-250.00"));
        assertEquals(0, new BigDecimal("-250.00").compareTo(transaction.getAmount()));
    }

    // Tests transactionInfo() console output
    @Test
    public void testTransactionInfo() {

        Transaction transaction = new Transaction(
                1001,
                "DEPOSIT",
                new BigDecimal("-250.00")
        );

        transaction.setTransactionDate(
                Timestamp.valueOf("2026-12-16 10:30:00"));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            transaction.transactionInfo();

        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString();

        assertTrue(result.contains("DEPOSIT"));
        assertTrue(result.contains("250.00"));
        assertTrue(result.contains(transaction.getTransactionReference().toString()));
        assertTrue(result.contains("2026-12-16"));
    }
}
