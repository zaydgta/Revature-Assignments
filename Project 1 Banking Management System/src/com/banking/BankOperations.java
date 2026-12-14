package com.banking;

import com.banking.model.*;
import com.banking.utility.*;
import com.banking.operations.*;
import java.util.*;

public class BankOperations {
	
	InputUtility iu = new InputUtility();
	BankingOperations bos = new BankingOperations();
	
	public void createCustomer() {
		
		System.out.print("Enter your name: ");
		String name = iu.stringInput();
		System.out.print("Enter your email: ");
		String email = iu.stringInputEmail();
		System.out.print("Enter your number: ");
		long number = iu.longInput();
		System.out.println();
		
		Customer customer = new Customer(name, email, number); 
		
		System.out.println("\u001B[94mCustomer " + name + " created with ID " + customer.getId() + "\u001B[0m");
		System.out.println();
		
		bos.sendToDatabase(customer);
	}
	
	public void createAccount() {
		
		String accountType = "Current";
		boolean found = false;
		
		System.out.print("Enter your customer ID: ");
		int id = iu.intInput();
		
		List<Customer> customers = bos.getAllCustomers();
		
		for (int i = 0; i < customers.size(); i++) {
			
			Customer customer = customers.get(i);
			
			if (id == customer.getId()) {
				
				found = true;
			}
		}
		
		if (found == false) {
			System.out.println("\u001B[31mCustomer ID doesn't exist. Use an existing customer ID.\u001B[0m");
			System.out.println();

			return;
		}
		
		System.out.print("Enter your account type (1 for Current, 2 for Savings): ");
		int type = iu.intInput();
		if (type == 1) {
			accountType = "Current";
		} else if (type == 2){
			accountType = "Savings";
		} else {
			System.out.println("Not valid. Account will be set to Current");
		}
		
		System.out.println();
		
		Account account = new Account(id, accountType);
		account.accountInfo();
		bos.sendToDatabase(account);
	}
	
	public void viewCustomerDetails() {
		
		boolean found = false;
		
		System.out.print("Enter your customer ID: ");
		int id = iu.intInput();
		System.out.println();
		
		List<Customer> customers = bos.getAllCustomers();
		
		for (int i = 0; i < customers.size(); i++) {
			if (id == customers.get(i).getId()) {
				customers.get(i).customerInfo();
				found = true;
				break;
			} 
		}
		
		if (found == false) {
			System.out.println("\u001B[94mThis ID doesn't match a customer\u001B[0m");
			System.out.println();
		}
	}
	
	public void depositMoney() {
		
		boolean found = false;
		
		System.out.print("Enter your account number: ");
		int accountNumber = iu.intInput();
		System.out.print("Enter the amount you want to deposit: ");
		double amount = iu.doubleInput();
		System.out.println();
				
		List<Account> accounts = bos.getAllAccounts();
		
		if (amount > 0) {
			for (int i = 0; i < accounts.size(); i++) {
				
				Account account = accounts.get(i);
				
				if (accountNumber == account.getAccountNumber()) {
					
					account.deposit(amount);
					System.out.println("\u001B[94mDeposit complete. The account balance is now: $" + account.getBalance() + "\u001B[0m");
					System.out.println();
					bos.updateAccountInDatabase(account);
					
					Transaction transaction = new Transaction(accountNumber, "DEPOSIT", amount, null);
					bos.sendToDatabase(transaction);
					
					found = true;
				}
			}
		} else {
			System.out.println("\u001B[31mAmount should be greater than zero, redo the option.\u001B[0m");
			System.out.println();
			found = true;
		}
		
		if (found == false) {
			System.out.println("\u001B[31mAccount number doesn't exist. Use a valid account number.\u001B[0m");
			System.out.println();
		}
	}
	
	public void withdrawMoney() {
		
		boolean found = false;
		
		System.out.print("Enter your account number: ");
		int accountNumber = iu.intInput();
		System.out.print("Enter the amount you want to withdraw: ");
		double amount = iu.doubleInput();
		System.out.println();
		
		List<Account> accounts = bos.getAllAccounts();
		
		if (amount > 0) {
			for (int i = 0; i < accounts.size(); i++) {
				
				Account account = accounts.get(i);
				
				if (accountNumber == account.getAccountNumber()) {
					
					double currentBalance = account.getBalance();
					
					if (currentBalance >= amount) {
						
						account.withdraw(amount);
						System.out.println("\u001B[94mWithdrawal complete. The account balance is now: $" + account.getBalance() + "\u001B[0m");
						System.out.println();
						bos.updateAccountInDatabase(account);
						
						Transaction transaction = new Transaction(accountNumber, "WITHDRAWAL", amount, null);
						bos.sendToDatabase(transaction);
						
						found = true;
					} else {
						System.out.println("\u001B[31mInsufficient balance, please withdraw a smaller amount.\u001B[0m");
						System.out.println("\u001B[94mThe account balance is: $" + account.getBalance() + "\u001B[0m");
						System.out.println();
						found = true;
					}
				}
			}
		} else {
			System.out.println("\u001B[31mAmount should be greater than zero, redo the option.\u001B[0m");
			System.out.println();
			found = true;
		}
		
		if (found == false) {
			System.out.println("\u001B[31mAccount number doesn't exist. Use a valid account number.\u001B[0m");
			System.out.println();
		}
	}
	
	public void checkAccountBalance() {
		
		boolean found = false;
		
		System.out.print("Enter your account number: ");
		int accountNumber = iu.intInput();
		System.out.println();
		
		List<Account> accounts = bos.getAllAccounts();
		
		for (int i = 0; i < accounts.size(); i++) {
			if (accountNumber == accounts.get(i).getAccountNumber()) {
				
				System.out.println("\u001B[94mThe account balance is: $" + accounts.get(i).getBalance() + "\u001B[0m");
				System.out.println();
				found = true;
				break;
			} 
		}
		
		if (found == false) {
			System.out.println("\u001B[31mAccount number doesn't exist. Use a valid account number.\u001B[0m");
			System.out.println();
		}
	}
	
	public void transferMoney() {
				
		boolean found1 = false;
		boolean found2 = false;
		boolean amountError = false;
		boolean insufficentBalanceError = false;
		
		System.out.print("Enter the account number you want to transfer from: ");
		int accountNumber1 = iu.intInput();
		System.out.print("Enter the account number you want to transfer to: ");
		int accountNumber2 = iu.intInput();
		System.out.print("Enter the amount you want to transfer: ");
		double amount = iu.doubleInput();
		System.out.println();
		
		if (accountNumber1 == accountNumber2){
			System.out.println("\u001B[31mCannot transfer from the same bank account. Choose two unique accounts.\u001B[0m");
			System.out.println();
		} else {
			
			List<Account> accounts = bos.getAllAccounts();
			Account account1 = null;
			Account account2 = null;
			
			if (amount > 0) {
				// Validation for withdrawal
				for (int i = 0; i < accounts.size(); i++) {
					
					account1 = accounts.get(i);
					
					if (accountNumber1 == account1.getAccountNumber()) {
						
						double currentBalance = account1.getBalance();
						
						if (currentBalance >= amount) {
							found2 = true;
							break;
						} else {
							insufficentBalanceError = true;
							break;
						}
					}
				}
				
				// Validation for deposit
				for (int i = 0; i < accounts.size(); i++) {
					
					account2 = accounts.get(i);
					
					if (accountNumber2 == account2.getAccountNumber()) {
						found1 = true;
						break;
					}
				}
			} else {
				amountError = true;
			}
		
			if ((found1 && found2) == true){
				account2.deposit(amount);
				bos.updateAccountInDatabase(account2);
				System.out.println("\u001B[94mThe deposit account balance is now: $" + account2.getBalance() + "\u001B[0m");
				
				Transaction transaction1 = new Transaction(account2.getAccountNumber(), "TRANSFER", amount);
				bos.sendToDatabase(transaction1);
				
				account1.withdraw(amount);
				bos.updateAccountInDatabase(account1);
				System.out.println("\u001B[94mThe withdrawal account balance is now: $" + account1.getBalance() + "\u001B[0m");
				System.out.println("\u001B[94mTransfer succedeed.\u001B[0m");
				
				Transaction transaction2 = new Transaction(account1.getAccountNumber(), "TRANSFER", amount, transaction1.getTransactionReference());
				bos.sendToDatabase(transaction2);
				
			} else if (insufficentBalanceError == true){
				System.out.println("\u001B[31mInsufficient balance in the withdrawal account, please withdraw a smaller amount.\u001B[0m");
				System.out.println("\u001B[94mThe withdrawal account balance is: $" + account1.getBalance() + "\u001B[0m");
			} else if (amountError == true){
				System.out.println("\u001B[31mAmount should be greater than zero, redo the option.\u001B[0m");
			} else if (found2 == false) {
				System.out.println("\u001B[31mThe withdrawal account number doesn't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			} else if (found1 == false){
				System.out.println("\u001B[31mThe deposit account number doesn't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			} else {
				System.out.println("\u001B[31mBoth account numbers don't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			}
			System.out.println();
		}
	}
	
	public void viewTransactionHistory(){
		
		System.out.print("Enter your account number: ");
		int accountNumber = iu.intInput();
		System.out.println();
		
		List<Transaction> transactions = bos.getAllTransactions();
		List<Transaction> formattedTransactions = new ArrayList<>();
		
		for (int i = 0; i < transactions.size(); i++) {
			if (accountNumber == transactions.get(i).getAccountNumber()) {
				formattedTransactions.add(transactions.get(i));
			} 
		}
		
		if (formattedTransactions.isEmpty()){
			System.out.println("\u001B[31mThis account doesn't have any transactions.\u001B[0m");
			System.out.println();
		} else {
			
			System.out.println("\u001B[94mTransaction Details:");
		    System.out.println("+-----------------------+------------------+--------------------+--------------------------------------+");
			System.out.printf("|    %-18s | %-15s | %-17s |        %-29s | %n",
					"Transaction Date", "Transaction Type", "Transaction Amount", "Transaction Reference");
		    System.out.println("+-----------------------+------------------+--------------------+--------------------------------------+");

			for (int i = 0; i < formattedTransactions.size(); i++) {
				formattedTransactions.get(i).transactionInfo();
			} 
			
		    System.out.println();
		}
	}
}
