package com.banking;

import com.banking.exception.InsufficientBalanceException;
import com.banking.model.*;
import com.banking.utility.*;
import com.banking.operations.*;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.*;

public class BankOperations {
	
	InputUtility iu = new InputUtility();
	BankingOperations bos = new BankingOperations();
	
	public void createCustomer() {
		
		System.out.print("Enter your name: ");
		String name = iu.stringInput();
		System.out.print("Enter your email: ");
		String email = iu.emailInput();
		System.out.print("Enter your number: ");
		String number = iu.phoneInput();
		System.out.println();
		
		try {
			bos.conn.setAutoCommit(false);
			
			Customer customer = new Customer(name, email, number); 
			bos.sendToDatabase(customer);

			bos.conn.commit();
			System.out.println("\u001B[94mCustomer " + name + " created with ID " + customer.getId() + "\u001B[0m");	
			System.out.println();
			
		} catch (SQLException e) {
			try {
				bos.conn.rollback();
				System.out.println("\u001B[31mCustomer creation failed.\u001B[0m");

			} catch (SQLException rollbackError) {
				rollbackError.printStackTrace();
			}
			
			e.printStackTrace();
			
		} finally {
		  try {
		        bos.conn.setAutoCommit(true);
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
	}
	
	public void createAccount() {
		
		String accountType = "Current";
		boolean found = false;
		Account account;
		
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
			account = new CurrentAccount(id, accountType);
		} else if (type == 2){
			accountType = "Savings";
			account = new SavingsAccount(id, accountType);
		} else {
			System.out.println("Not valid. Account will be set to Current");
			account = new CurrentAccount(id, accountType);
		}
		System.out.println();
		
		try {
			bos.conn.setAutoCommit(false);
			
			bos.sendToDatabase(account);

			bos.conn.commit();
			account.accountInfo();		
			System.out.println();
			
		} catch (SQLException e) {
			try {
				bos.conn.rollback();
				System.out.println("\u001B[31mAccount creation failed.\u001B[0m");

			} catch (SQLException rollbackError) {
				rollbackError.printStackTrace();
			}
			
			e.printStackTrace();
			
		} finally {
		  try {
		        bos.conn.setAutoCommit(true);
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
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
		BigDecimal amount = iu.BigDecimalInput();
		System.out.println();
				
		List<Account> accounts = bos.getAllAccounts();
		
		if (amount.compareTo(BigDecimal.ZERO) > 0) {
			for (int i = 0; i < accounts.size(); i++) {
				
				Account account = accounts.get(i);
				
				if (accountNumber == account.getAccountNumber()) {
					
					try {
						bos.conn.setAutoCommit(false);
						
						account.deposit(amount);
						bos.updateAccountInDatabase(account);
						
						Transaction transaction = new Transaction(accountNumber, "DEPOSIT", amount);
						bos.sendToDatabase(transaction);

						bos.conn.commit();
						System.out.println("\u001B[94mDeposit complete. The account balance is now: $" + account.getBalance() + "\u001B[0m");
						System.out.println();
						
					} catch (SQLException e) {
						try {
							bos.conn.rollback();
							System.out.println("\u001B[31mDeposit failed. Failed.\u001B[0m");

						} catch (SQLException rollbackError) {
							rollbackError.printStackTrace();
						}
						
						e.printStackTrace();
						
					} finally {
					  try {
					        bos.conn.setAutoCommit(true);
					    } catch (SQLException e) {
					        e.printStackTrace();
					    }
					}
					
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
		BigDecimal amount = iu.BigDecimalInput();
		System.out.println();
		
		List<Account> accounts = bos.getAllAccounts();
		
		if (amount.compareTo(BigDecimal.ZERO) > 0) {
			for (int i = 0; i < accounts.size(); i++) {
				
				Account account = accounts.get(i);
				
				if (accountNumber == account.getAccountNumber()) {
					
					BigDecimal currentBalance = account.getBalance();
					
					if (currentBalance.compareTo(amount) >= 0) {
						
						try {
							bos.conn.setAutoCommit(false);
							account.withdraw(amount);
							
							amount = amount.multiply(BigDecimal.valueOf(-1)); // To make withdrawal amount appear negative in the database
							Transaction transaction = new Transaction(accountNumber, "WITHDRAWAL", amount);
							bos.updateAccountInDatabase(account);
							bos.sendToDatabase(transaction);

							bos.conn.commit();
							System.out.println("\u001B[94mWithdrawal complete. The account balance is now: $" + account.getBalance() + "\u001B[0m");
							System.out.println();
							
						} catch (SQLException | InsufficientBalanceException e) {
							try {
								bos.conn.rollback();
								System.out.println("\u001B[31mWithdrawal failed.\u001B[0m");

							} catch (SQLException rollbackError) {
								rollbackError.printStackTrace();
							}
							
							e.printStackTrace();
							
						} finally {
						  try {
						        bos.conn.setAutoCommit(true);
						    } catch (SQLException e) {
						        e.printStackTrace();
						    }
						}
						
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
		BigDecimal amount = iu.BigDecimalInput();
		System.out.println();
		
		if (accountNumber1 == accountNumber2){
			System.out.println("\u001B[31mCannot transfer from the same bank account. Choose two unique accounts.\u001B[0m");
			System.out.println();
		} else {
			
			List<Account> accounts = bos.getAllAccounts();
			Account account1 = null;
			Account account2 = null;
			
			if (amount.compareTo(BigDecimal.ZERO) > 0) {
				
				// Validation for withdrawal
				for (int i = 0; i < accounts.size(); i++) {
					
					account1 = accounts.get(i);
					
					if (accountNumber1 == account1.getAccountNumber()) {
						
						BigDecimal currentBalance = account1.getBalance();
						
						if (currentBalance.compareTo(amount) >= 0) {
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
				try {
					bos.conn.setAutoCommit(false);
					
					account2.deposit(amount);
					bos.updateAccountInDatabase(account2);
					
					Transaction transaction1 = new Transaction(account2.getAccountNumber(), "TRANSFER", amount);
					bos.sendToDatabase(transaction1);
					
					account1.withdraw(amount);
					bos.updateAccountInDatabase(account1);
					
					amount = amount.multiply(BigDecimal.valueOf(-1)); // To make withdrawal amount appear negative in the database
					Transaction transaction2 = new Transaction(account1.getAccountNumber(), "TRANSFER", amount, transaction1.getTransactionReference());
					bos.sendToDatabase(transaction2);
										
					bos.conn.commit();					
					System.out.println("\u001B[94mThe deposit account balance is now: $" + account2.getBalance() + "\u001B[0m");
					System.out.println("\u001B[94mThe withdrawal account balance is now: $" + account1.getBalance() + "\u001B[0m");
					System.out.println("\u001B[94mTransfer succeeded.\u001B[0m");
					
				} catch (SQLException | InsufficientBalanceException e) {
					try {
						bos.conn.rollback();
						System.out.println("\u001B[31mTransfer Failed.\u001B[0m");

					} catch (SQLException rollbackError) {
						rollbackError.printStackTrace();
					}
					
					e.printStackTrace();
					
				} finally {
				  try {
				        bos.conn.setAutoCommit(true);
				    } catch (SQLException e) {
				        e.printStackTrace();
				    }
				}
						
			} else if (insufficentBalanceError == true){
				System.out.println("\u001B[31mInsufficient balance in the withdrawal account, please withdraw a smaller amount.\u001B[0m");
				System.out.println("\u001B[94mThe withdrawal account balance is: $" + account1.getBalance() + "\u001B[0m");
			} else if (amountError == true){
				System.out.println("\u001B[31mAmount should be greater than zero, redo the option.\u001B[0m");
			} else if (found1 == false && found2 == false) {
				System.out.println("\u001B[31mBoth account numbers don't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			} else if (found1 == false){
				System.out.println("\u001B[31mThe deposit account number doesn't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			} else if (found2 == false){
				System.out.println("\u001B[31mThe withdrawal account number doesn't exist. Use a valid account number.\u001B[0m");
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
		
		// Prints out all details regarding a summary
		if (formattedTransactions.isEmpty()){
			System.out.println("\u001B[31mThis account doesn't have any transactions.\u001B[0m");
			System.out.println();
		} else {
			
			// Prints out all details regarding a transaction
			System.out.println("\u001B[94mTransaction Details:");
		    System.out.println("+-----------------------+------------------+--------------------+--------------------------------------+");
			System.out.printf("|    %-18s | %-15s | %-17s |        %-29s | %n",
					"Transaction Date", "Transaction Type", "Transaction Amount", "Transaction Reference");
		    System.out.println("+-----------------------+------------------+--------------------+--------------------------------------+");

			for (int i = 0; i < formattedTransactions.size(); i++) {
				formattedTransactions.get(i).transactionInfo();
			} 
			
		    System.out.println();
		    
		    // Prints out transaction numerical summary
		    System.out.print("\u001B[94mTotal amount deposited to account: $");
		    BigDecimal totalAmountDeposited = formattedTransactions.stream()
		    	.filter(t -> t.getAccountNumber() == accountNumber && t.getTransactionType().equals("DEPOSIT"))
		    	.map(Transaction::getAmount)
		    	.reduce(BigDecimal.ZERO, BigDecimal::add);
		    System.out.println(totalAmountDeposited);

		    System.out.print("Total amount withdrawn from account: $");
		    BigDecimal totalAmountWithdrawn = formattedTransactions.stream()
		    	.filter(t -> t.getAccountNumber() == accountNumber && t.getTransactionType().equals("WITHDRAWAL"))
		    	.map(Transaction::getAmount)
		    	.reduce(BigDecimal.ZERO, BigDecimal::add).abs();
		    System.out.println(totalAmountWithdrawn);
		    
		    System.out.print("Total amount transferred to account: $");
		    BigDecimal totalAmountTransferredTo = formattedTransactions.stream()
		    	.filter(t -> t.getAccountNumber() == accountNumber && 
		    	t.getTransactionType().equals("TRANSFER") && t.getAmount().compareTo(BigDecimal.ZERO) > 0)
		    	.map(Transaction::getAmount)
		    	.reduce(BigDecimal.ZERO, BigDecimal::add);
		    System.out.println(totalAmountTransferredTo);
		    
		    System.out.print("Total amount transferred from account: $");
		    BigDecimal totalAmountTransferredFrom = formattedTransactions.stream()
		    	.filter(t -> t.getAccountNumber() == accountNumber && 
		    	t.getTransactionType().equals("TRANSFER") && t.getAmount().compareTo(BigDecimal.ZERO) < 0)
		    	.map(Transaction::getAmount)
		    	.reduce(BigDecimal.ZERO, BigDecimal::add).abs();
		    System.out.println(totalAmountTransferredFrom);
		    
		    System.out.println("Total amount gained: $" + totalAmountDeposited.add(totalAmountTransferredTo));
		    System.out.println("Total amount lost: $" + (totalAmountWithdrawn.add(totalAmountTransferredFrom)));
		    
		    System.out.println("\u001B[0m");
		}
	}
}
