package com.banking;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		BankOperations bo = new BankOperations();
		
		//Customer cus1 = new Customer("Zayd", "zaydgta@gmail.com", 4087752991L);
		//cus1.customerInfo();
		
		//Customer cus2 = new Customer("Dyaz", "atgdyaz@gmail.com", 1992577804L);
		//cus2.customerInfo();
		
		//Account acc1 = new Account(cus1.getId(), 1);
		//acc1.accountInfo();
		
		//Account acc2 = new Account(cus2.getId(), 2);
		//acc2.accountInfo();
	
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
			
			choice = sc.nextInt();
			sc.nextLine();
			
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
				break;
				
			case 5:
				break;
				
			case 6:
				break;
				
			case 7:
				break;
				
			case 8:
				break;
				
			case 9:
				System.out.println("Exited program.");
				break;
				
			default:
				System.out.println("Complete");
			}
		} while (choice != 9);
	}
}