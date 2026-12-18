package com.banking;

import com.banking.exception.InsufficientBalanceException;
import com.banking.model.*;
import com.banking.utility.*;
import com.banking.operations.*;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankOperations {

	private static final Logger logger = LoggerFactory.getLogger(BankOperations.class);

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
			logger.info("Customer {} created with ID {}", name, customer.getId());
			System.out.println("\u001B[94mCustomer " + name + " created with ID " + customer.getId() + "\u001B[0m");
			System.out.println();

		} catch (SQLException e) {
			logger.error("Customer creation failed for {}", name, e);
			try {
				bos.conn.rollback();
				System.out.println("\u001B[31mCustomer creation failed.\u001B[0m");

			} catch (SQLException rollbackError) {
				logger.error("Rollback failed during customer creation", rollbackError);
				rollbackError.printStackTrace();
			}

			e.printStackTrace();

		} finally {
			try {
				bos.conn.setAutoCommit(true);
			} catch (SQLException e) {
				logger.error("Failed to restore auto-commit after customer creation", e);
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
			logger.warn("Account creation attempted with nonexistent customer ID {}", id);
			System.out.println("\u001B[31mCustomer ID doesn't exist. Use an existing customer ID.\u001B[0m");
			System.out.println();

			return;
		}

		System.out.print("Enter your account type (1 for Current, 2 for Savings): ");
		int type = iu.intInput();
		if (type == 1) {
			accountType = "Current";
			account = new CurrentAccount(id, accountType);
		} else if (type == 2) {
			accountType = "Savings";
			account = new SavingsAccount(id, accountType);
		} else {
			logger.warn("Invalid account type {} entered for customer ID {}. Defaulting to Current", type, id);
			System.out.println("Not valid. Account will be set to Current");
			account = new CurrentAccount(id, accountType);
		}
		System.out.println();

		try {
			bos.conn.setAutoCommit(false);

			bos.sendToDatabase(account);

			bos.conn.commit();
			logger.info("{} account created for customer ID {}", accountType, id);
			account.accountInfo();
			System.out.println();

		} catch (SQLException e) {
			logger.error("Account creation failed for customer ID {}", id, e);
			try {
				bos.conn.rollback();
				System.out.println("\u001B[31mAccount creation failed.\u001B[0m");

			} catch (SQLException rollbackError) {
				logger.error("Rollback failed during account creation for customer ID {}", id, rollbackError);
				rollbackError.printStackTrace();
			}

			e.printStackTrace();

		} finally {
			try {
				bos.conn.setAutoCommit(true);
			} catch (SQLException e) {
				logger.error("Failed to restore auto-commit after account creation", e);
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
			logger.warn("Customer details requested for nonexistent customer ID {}", id);
			System.out.println("\u001B[94mThis ID doesn't match a customer\u001B[0m");
			System.out.println();
		} else {
			logger.info("Customer details viewed for customer ID {}", id);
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
						logger.info("Deposit of {} completed for account {}", amount, accountNumber);
						System.out.println("\u001B[94mDeposit complete. The account balance is now: $" + account.getBalance() + "\u001B[0m");
						System.out.println();

					} catch (SQLException e) {
						logger.error("Deposit failed for account {} with amount {}", accountNumber, amount, e);
						try {
							bos.conn.rollback();
							System.out.println("\u001B[31mDeposit failed. Failed.\u001B[0m");

						} catch (SQLException rollbackError) {
							logger.error("Rollback failed during deposit for account {}", accountNumber, rollbackError);
							rollbackError.printStackTrace();
						}

						e.printStackTrace();

					} finally {
						try {
							bos.conn.setAutoCommit(true);
						} catch (SQLException e) {
							logger.error("Failed to restore auto-commit after deposit", e);
							e.printStackTrace();
						}
					}

					found = true;
				}
			}
		} else {
			logger.warn("Invalid deposit amount {} attempted for account {}", amount, accountNumber);
			System.out.println("\u001B[31mAmount should be greater than zero, redo the option.\u001B[0m");
			System.out.println();
			found = true;
		}

		if (found == false) {
			logger.warn("Deposit attempted on nonexistent account {}", accountNumber);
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
							logger.info("Withdrawal of {} completed for account {}", amount.abs(), accountNumber);
							System.out.println("\u001B[94mWithdrawal complete. The account balance is now: $" + account.getBalance() + "\u001B[0m");
							System.out.println();

						} catch (SQLException | InsufficientBalanceException e) {
							logger.error("Withdrawal failed for account {} with amount {}", accountNumber, amount.abs(), e);
							try {
								bos.conn.rollback();
								System.out.println("\u001B[31mWithdrawal failed.\u001B[0m");

							} catch (SQLException rollbackError) {
								logger.error("Rollback failed during withdrawal for account {}", accountNumber, rollbackError);
								rollbackError.printStackTrace();
							}

							e.printStackTrace();

						} finally {
							try {
								bos.conn.setAutoCommit(true);
							} catch (SQLException e) {
								logger.error("Failed to restore auto-commit after withdrawal", e);
								e.printStackTrace();
							}
						}

						found = true;
					} else {
						logger.warn("Insufficient balance for withdrawal from account {}. Requested: {}, Available: {}",
								accountNumber, amount, currentBalance);
						System.out.println("\u001B[31mInsufficient balance, please withdraw a smaller amount.\u001B[0m");
						System.out.println("\u001B[94mThe account balance is: $" + account.getBalance() + "\u001B[0m");
						System.out.println();
						found = true;
					}
				}
			}
		} else {
			logger.warn("Invalid withdrawal amount {} attempted for account {}", amount, accountNumber);
			System.out.println("\u001B[31mAmount should be greater than zero, redo the option.\u001B[0m");
			System.out.println();
			found = true;
		}

		if (found == false) {
			logger.warn("Withdrawal attempted on nonexistent account {}", accountNumber);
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
				logger.info("Balance viewed for account {}", accountNumber);
				found = true;
				break;
			}
		}

		if (found == false) {
			logger.warn("Balance requested for nonexistent account {}", accountNumber);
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

		if (accountNumber1 == accountNumber2) {
			logger.warn("Transfer attempted between identical account numbers: {}", accountNumber1);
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

			if ((found1 && found2) == true) {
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
					logger.info("Transfer of {} completed from account {} to account {}", amount.abs(), accountNumber1, accountNumber2);
					System.out.println("\u001B[94mThe deposit account balance is now: $" + account2.getBalance() + "\u001B[0m");
					System.out.println("\u001B[94mThe withdrawal account balance is now: $" + account1.getBalance() + "\u001B[0m");
					System.out.println("\u001B[94mTransfer succeeded.\u001B[0m");

				} catch (SQLException | InsufficientBalanceException e) {
					logger.error("Transfer failed from account {} to account {} with amount {}", accountNumber1, accountNumber2, amount.abs(), e);
					try {
						bos.conn.rollback();
						System.out.println("\u001B[31mTransfer Failed.\u001B[0m");

					} catch (SQLException rollbackError) {
						logger.error("Rollback failed during transfer from account {} to account {}", accountNumber1, accountNumber2, rollbackError);
						rollbackError.printStackTrace();
					}

					e.printStackTrace();

				} finally {
					try {
						bos.conn.setAutoCommit(true);
					} catch (SQLException e) {
						logger.error("Failed to restore auto-commit after transfer", e);
						e.printStackTrace();
					}
				}

			} else if (insufficentBalanceError == true) {
				logger.warn("Insufficient balance for transfer from account {}. Requested amount: {}", accountNumber1, amount);
				System.out.println("\u001B[31mInsufficient balance in the withdrawal account, please withdraw a smaller amount.\u001B[0m");
				System.out.println("\u001B[94mThe withdrawal account balance is: $" + account1.getBalance() + "\u001B[0m");
			} else if (amountError == true) {
				logger.warn("Invalid transfer amount {} attempted from account {} to account {}", amount, accountNumber1, accountNumber2);
				System.out.println("\u001B[31mAmount should be greater than zero, redo the option.\u001B[0m");
			} else if (found1 == false && found2 == false) {
				logger.warn("Transfer attempted with nonexistent source account {} and destination account {}", accountNumber1, accountNumber2);
				System.out.println("\u001B[31mBoth account numbers don't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			} else if (found1 == false) {
				logger.warn("Transfer attempted with nonexistent destination account {}", accountNumber2);
				System.out.println("\u001B[31mThe deposit account number doesn't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			} else if (found2 == false) {
				logger.warn("Transfer attempted with nonexistent source account {}", accountNumber1);
				System.out.println("\u001B[31mThe withdrawal account number doesn't exist. Use a valid account number.\u001B[0m");
				System.out.println("\u001B[31mTransfer failed.\u001B[0m");
			}
			System.out.println();
		}
	}

	public void viewTransactionHistory() {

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
		if (formattedTransactions.isEmpty()) {
			logger.info("No transaction history found for account {}", accountNumber);
			System.out.println("\u001B[31mThis account doesn't have any transactions.\u001B[0m");
			System.out.println();
		} else {
			logger.info("Transaction history viewed for account {}. Number of transactions: {}", accountNumber, formattedTransactions.size());

			// Prints out all details regarding a transaction
			System.out.println("\u001B[94mTransaction Details for Customer " + formattedTransactions.get(0).getCustomerName()
					+ " with account number " + formattedTransactions.get(0).getAccountNumber()	+ ": ");
			System.out.println();
			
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
