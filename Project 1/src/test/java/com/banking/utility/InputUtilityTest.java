
package com.banking.utility;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.math.BigDecimal;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InputUtilityTest {

    private InputStream originalIn;
    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    public void setUp() {
        originalIn = System.in;
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    public void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    // Tests valid integer input
    @Test
    public void testIntInput() {
        System.setIn(new ByteArrayInputStream("25\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals(25, input.intInput());
    }

    // Tests invalid integer input followed by valid input
    @Test
    public void testInvalidIntInput() {
        System.setIn(new ByteArrayInputStream("abc\n42\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals(42, input.intInput());
    }

    // Tests valid phone number input
    @Test
    public void testPhoneInput() {
        System.setIn(new ByteArrayInputStream("1234567890\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals("1234567890", input.phoneInput());
    }

    // Tests invalid phone number followed by valid input
    @Test
    public void testInvalidPhoneInput() {
        System.setIn(new ByteArrayInputStream("12345\n1234567890\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals("1234567890", input.phoneInput());
    }

    // Tests valid BigDecimal input
    @Test
    public void testBigDecimalInput() {
        System.setIn(new ByteArrayInputStream("250.75\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals(0, new BigDecimal("250.75").compareTo(input.BigDecimalInput()));
    }

    // Tests invalid BigDecimal input followed by valid input
    @Test
    public void testInvalidBigDecimalInput() {
        System.setIn(new ByteArrayInputStream("abc\n500.50\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals(0, new BigDecimal("500.50").compareTo(input.BigDecimalInput()));
    }

    // Tests valid string input
    @Test
    public void testStringInput() {
        System.setIn(new ByteArrayInputStream("John\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals("John", input.stringInput());
    }

    // Tests invalid string input followed by valid input
    @Test
    public void testInvalidStringInput() {
        System.setIn(new ByteArrayInputStream(" \nJ\nJohn123\nJohn\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals("John", input.stringInput());
    }

    // Tests valid email input
    @Test
    public void testEmailInput() {
        System.setIn(new ByteArrayInputStream("john@email.com\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals("john@email.com", input.emailInput());
    }

    // Tests invalid email input followed by valid input
    @Test
    public void testInvalidEmailInput() {
        System.setIn(new ByteArrayInputStream("invalid-email\njohn@email.com\n".getBytes()));
        InputUtility input = new InputUtility();

        assertEquals("john@email.com", input.emailInput());
    }
}
