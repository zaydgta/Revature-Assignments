package com.banking;

import com.banking.utility.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
	
	private static final Logger logger = LoggerFactory.getLogger(Main.class);

	public static void main(String[] args) {
		
		logger.info("Banking Management System started");
		
		InputUtility iu = new InputUtility();		
		BankOperations bo = new BankOperations();
	
		int choice;
		
		do {
			System.out.println("====================================");
			System.out.println("       BANKING MANAGEMENT SYSTEM");
			System.out.println("====================================");
			System.out.println("1. Create Customer");
			System.out.println("2. Create Bank Account");
			System.out.println("3. View Customer Details");
			System.out.println("4. Deposit Money");
			System.out.println("5. Withdraw Money");
			System.out.println("6. Check Account Balance");
			System.out.println("7. Transfer Money");
			System.out.println("8. View Transaction History");
			System.out.println("9. Exit");
			System.out.println();
			System.out.print("Enter your choice: ");
			
			choice = iu.intInput();
			logger.info("User selected menu option: {}", choice);
			
			switch (choice) {
			case 1:
				bo.createCustomer();
				break;
				
			case 2:
				bo.createAccount();
				break;
				
			case 3:
				bo.viewCustomerDetails();
				break;
				
			case 4:
				bo.depositMoney();
				break;
				
			case 5:
				bo.withdrawMoney();
				break;
				
			case 6:
				bo.checkAccountBalance();
				break;
				
			case 7:
				bo.transferMoney();
				break;
				
			case 8:
				bo.viewTransactionHistory();
				break;
				
			case 9:
				
				logger.info("Banking Management System exited");
				System.out.println("Exited program.");
				break;
				
			default:
				
				logger.warn("Invalid menu option selected: {}", choice);
				System.out.println("\u001B[31mThat is not an option. Please select a valid option.\u001B[0m");
				System.out.println();
			}
		} while (choice != 9);
	}
}