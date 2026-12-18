
package com.banking.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

public class CustomerTest {

    // Tests default constructor
    @Test
    public void testDefaultConstructor() {
        Customer customer = new Customer();

        assertNotNull(customer);
        assertNull(customer.getName());
        assertNull(customer.getEmail());
        assertNull(customer.getNumber());
        assertTrue(customer.getId() >= 0 && customer.getId() < 500000);
    }

    // Tests constructor with name, email, and number
    @Test
    public void testCustomerConstructor() {
        Customer customer = new Customer("John", "john@email.com", "1234567890");

        assertEquals("John", customer.getName());
        assertEquals("john@email.com", customer.getEmail());
        assertEquals("1234567890", customer.getNumber());
        assertTrue(customer.getId() >= 0 && customer.getId() < 500000);
    }

    // Tests constructor with all arguments
    @Test
    public void testCustomerConstructorWithAllArguments() {
        Customer customer = new Customer("Jane", "jane@email.com", "9876543210", 12345);

        assertEquals("Jane", customer.getName());
        assertEquals("jane@email.com", customer.getEmail());
        assertEquals("9876543210", customer.getNumber());
        assertEquals(12345, customer.getId());
    }

    // Tests name and email getters/setters
    @Test
    public void testCustomerNameAndEmail() {
        Customer customer = new Customer();

        customer.setName("Alice");
        customer.setEmail("alice@email.com");

        assertEquals("Alice", customer.getName());
        assertEquals("alice@email.com", customer.getEmail());
    }

    // Tests phone number and ID getters/setters
    @Test
    public void testCustomerNumberAndId() {
        Customer customer = new Customer();

        customer.setNumber("5551234567");
        customer.setId(54321);

        assertEquals("5551234567", customer.getNumber());
        assertEquals(54321, customer.getId());
    }

    // Tests null values
    @Test
    public void testNullValues() {
        Customer customer = new Customer();

        customer.setName(null);
        customer.setEmail(null);
        customer.setNumber(null);

        assertNull(customer.getName());
        assertNull(customer.getEmail());
        assertNull(customer.getNumber());
    }

    // Tests empty strings
    @Test
    public void testEmptyStrings() {
        Customer customer = new Customer("", "", "");

        assertEquals("", customer.getName());
        assertEquals("", customer.getEmail());
        assertEquals("", customer.getNumber());
    }

    // Tests whitespace strings
    @Test
    public void testWhitespaceStrings() {
        Customer customer = new Customer(" ", " ", " ");

        assertEquals(" ", customer.getName());
        assertEquals(" ", customer.getEmail());
        assertEquals(" ", customer.getNumber());
    }

    // Tests negative ID
    @Test
    public void testNegativeId() {
        Customer customer = new Customer("John", "john@email.com", "1234567890", -1);

        assertEquals(-1, customer.getId());
    }

    // Tests customerInfo() console output
    @Test
    public void testCustomerInfo() {
        Customer customer = new Customer("John", "john@email.com", "1234567890", 12345);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            customer.customerInfo();
        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString();

        assertTrue(result.contains("John"));
        assertTrue(result.contains("john@email.com"));
        assertTrue(result.contains("1234567890"));
        assertTrue(result.contains("12345"));
        assertTrue(result.contains("Customer Details:"));
    }

    // Tests updating customer details
    @Test
    public void testUpdateCustomerDetails() {
        Customer customer = new Customer("John", "john@email.com", "1234567890", 12345);

        customer.setName("Mike");
        customer.setEmail("mike@email.com");
        customer.setNumber("5555555555");
        customer.setId(54321);

        assertEquals("Mike", customer.getName());
        assertEquals("mike@email.com", customer.getEmail());
        assertEquals("5555555555", customer.getNumber());
        assertEquals(54321, customer.getId());
    }
}
