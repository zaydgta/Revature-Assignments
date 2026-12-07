package com.banking;

import com.banking.model.Account;
import com.banking.model.Customer;
import java.util.Scanner;

public class BankOperations {
	
	Scanner sc = new Scanner(System.in);
	Customer[] customers = new Customer[100];
	int customerCount = 0;
	
	public void createCustomer() {
		
		System.out.print("Enter your name: ");
		String name = sc.nextLine();
		System.out.print("Enter your email: ");
		String email = sc.nextLine();
		System.out.print("Enter your number: ");
		long number = sc.nextLong();
		sc.nextLine();
		System.out.println();
		
		Customer customer = new Customer(name, email, number);
		customers[customerCount] = customer; 
		customerCount++;
		System.out.println("\u001B[94mCustomer " + name + " created with ID " + customer.getId() + "\u001B[0m");
		System.out.println();
	}
	
	public void createAccount() {
		
		System.out.print("Enter your customer ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter your account type (1 for Current, 2 for Savings): ");
		int accountType = sc.nextInt();
		sc.nextLine();
		System.out.println();
		
		Account account = new Account(id, accountType);
		System.out.println("\u001B[94mAccount created for ID " + id + "\u001B[0m");
		System.out.println();
		
		//account.accountInfo();
		
	}
	
	public void viewCustomerDetails() {
		
		System.out.print("Enter your customer ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println();
		
		for (int i = 0; i < customerCount; i++) {
			if (customers[i].getId() == id) {
				customers[i].customerInfo();
			}
		}
	}
}
