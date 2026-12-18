
package com.banking.utility;

import java.math.BigDecimal;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InputUtility {
	
	private static final Logger logger = LoggerFactory.getLogger(InputUtility.class);
	
	private Scanner sc = new Scanner(System.in);
	
	public int intInput() {
		
		while (true) {
			try {	
				
				int temp = sc.nextInt();
				sc.nextLine();
				return temp;
			
			} catch (InputMismatchException e) {
				logger.warn("Invalid integer input entered");
				System.out.println("Invalid type. Please enter a whole number.");
				sc.nextLine();
			}
		}
	}

	public String phoneInput() {
		
		while (true) {
			try {	
				String temp = sc.nextLine();
				
				if (!temp.matches("[0-9]{10}")) {
					throw new IllegalArgumentException("Input must be 10 digits.\nType it again:");
				}
				
				return temp;
			
			} catch (InputMismatchException e) {
				logger.warn("Invalid phone number input type");
				System.out.println("Invalid type. Please enter whole numbers only.");
			} catch (IllegalArgumentException e) {
				logger.warn("Invalid phone number entered: {}", e.getMessage());
				System.out.println(e.getMessage());
			}
		}
	}
	
	public BigDecimal BigDecimalInput() {
		
		while (true) {
			try {	
				
				BigDecimal temp = sc.nextBigDecimal();
				sc.nextLine();
				return temp;
			
			} catch (InputMismatchException e) {
				logger.warn("Invalid decimal number input entered");
				System.out.println("Invalid type. Please enter a valid number (It can include decimals).");
				sc.nextLine();
			}
		}
	}
	
	public String stringInput() {
		
		while (true) {
			try {
				
				String temp = sc.nextLine();
				
				if (temp.isBlank()) {
					throw new IllegalArgumentException("Input cannot be empty. Use a valid input.");
				}
				
				if (!temp.matches("[A-Za-z]{2,30}(?: [A-Za-z]+)*")) {
					throw new IllegalArgumentException("Input must contain a minimum of 2 letters and valid characters.");
				}
				
				return temp;
			
			} catch (InputMismatchException e) {
				logger.warn("Invalid string input type");
				System.out.println("Invalid type. Please enter a string.");;
			} catch (IllegalArgumentException e) {
				logger.warn("Invalid string input: {}", e.getMessage());
				System.out.println(e.getMessage());
			}
		}
	}
	
	public String emailInput() {
		
		while (true) {
			try {
				
				String temp = sc.nextLine();
				
				if (temp.isBlank()) {
					throw new IllegalArgumentException("Input cannot be empty. Use a valid input.");
				}
				
				if (!temp.matches("[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,50}")) {
					throw new IllegalArgumentException("Email must be in the form '[blank]@[blank].[blank]'\nType it again:");
				}
				
				return temp;
			
			} catch (InputMismatchException e) {
				logger.warn("Invalid email input type");
				System.out.println("Invalid type. Please enter a string.");;
			} catch (IllegalArgumentException e) {
				logger.warn("Invalid email entered: {}", e.getMessage());
				System.out.println(e.getMessage());
			}
		}
	}
}
