package com.banking.operations;

import java.sql.*;
import java.sql.Date;
import java.util.*;
import com.banking.database.*;
import com.banking.model.*;
import java.time.*;

public class BankingOperations {
	
	DBConnection dbc = new DBConnection();
	Connection conn = dbc.getConnection();
	
	//conn.setAutoCommit(false);

	
	// Customer
	// Converts Customer object to Database object
	public void sendToDatabase(Customer customer) {
				
		String sql = "INSERT INTO customers(customer_name, email, phone, customer_id) VALUES (?, ?, ?, ?)";
					
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, customer.getName());
			ps.setString(2, customer.getEmail());
			ps.setLong(3, customer.getNumber());
			ps.setInt(4, customer.getId());
			ps.executeUpdate();
							
			} catch (SQLException e) {
				e.printStackTrace();
		}
	}
	
	// Converts Database object to Customer object
	private Customer retrieveCustomerFromDatabase(ResultSet result) throws SQLException {
		Customer customer = new Customer();
		customer.setId(result.getInt("customer_id"));
		customer.setEmail(result.getString("email"));
		customer.setNumber(result.getLong("phone"));
		customer.setName(result.getString("customer_name"));
		return customer;
	}
	
	// Get all Customer objects from the Database
	public List<Customer> getAllCustomers() {
		String sql = "SELECT customer_id, customer_name, email, phone FROM customers";
		List<Customer> customers = new ArrayList<>();

		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(sql);

			while (result.next()) {
				Customer customer = retrieveCustomerFromDatabase(result);
				customers.add(customer);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return customers;
	}
	
	public void updateCustomerInDatabase(Customer customer) {
		String sql = "UPDATE customers SET customer_name = ?, email = ?, phone = ? WHERE customer_id = ?";
		
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, customer.getName());
			ps.setString(2, customer.getEmail());
			ps.setLong(3, customer.getNumber());
			ps.setInt(4, customer.getId());
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Account
	// Converts Account object to Database object
	public void sendToDatabase(Account account) {
		
		String sql = "INSERT INTO accounts(customer_id, account_type, account_number, balance, created_date) VALUES (?, ?, ?, ?, ?)";
		
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, account.getId());
			ps.setString(2, account.getAccountType());
			ps.setInt(3, account.getAccountNumber());
			ps.setDouble(4, account.getBalance());
			ps.setDate(5, Date.valueOf(LocalDate.now()));
			ps.executeUpdate();
				
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Converts Database object to Account object
	private Account retrieveAccountFromDatabase(ResultSet result) throws SQLException {
		Account account = new Account();
		account.setId(result.getInt("customer_id"));
		account.setAccountType(result.getString("account_type"));
		account.setAccountNumber(result.getInt("account_number"));
		account.setBalance(result.getDouble("balance"));
		return account;
	}
	
	public List<Account> getAllAccounts() {
		String sql = "SELECT account_number, customer_id, account_type, balance FROM accounts";
		List<Account> accounts = new ArrayList<>();
	
		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(sql);
	
			while (result.next()) {
				Account account = retrieveAccountFromDatabase(result);
				accounts.add(account);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	
		return accounts;
	}
	
	public void updateAccountInDatabase(Account account) {
		String sql = "UPDATE accounts SET account_type = ?, account_number = ?, balance = ? WHERE customer_id = ?";
		
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, account.getAccountType());
			ps.setInt(2, account.getAccountNumber());
			ps.setDouble(3, account.getBalance());
			ps.setInt(4, account.getId());
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Transaction
	// Converts Transaction object to Database object
	public void sendToDatabase(Transaction transaction) {
				
		String sql = "INSERT INTO transactions(transaction_id, account_number, transaction_type, amount, transaction_reference, "
				+ "transaction_date) VALUES (?, ?, ?, ?, ?, ?)";
					
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, transaction.getTransactionId());
			ps.setInt(2, transaction.getAccountNumber());
			ps.setString(3, transaction.getTransactionType());
			ps.setDouble(4, transaction.getAmount());
			
			if (transaction.getTransactionReference() != null) {
			    ps.setString(5, transaction.getTransactionReference().toString());
			} else {
			    ps.setNull(5, Types.VARCHAR);
			}
			
			ps.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now()));			
			ps.executeUpdate();
							
			} catch (SQLException e) {
				e.printStackTrace();
		}
	}
	
	// Converts Database object to Transaction object
	private Transaction retrieveTransactionFromDatabase(ResultSet result) throws SQLException {
		Transaction transaction = new Transaction();
		transaction.setTransactionId(result.getInt("transaction_id"));
		transaction.setAccountNumber(result.getInt("account_number"));
		transaction.setTransactionType(result.getString("transaction_type"));
		transaction.setAmount(result.getDouble("amount"));
		
		if (result.getString("transaction_reference") != null) {
			transaction.setTransactionReference(UUID.fromString(result.getString("transaction_reference")));
		} else {
			transaction.setTransactionReference(null);
		}
		
		transaction.setTransactionDate(result.getTimestamp("transaction_date"));
		
		return transaction;
	}
	
	// Get all Transaction objects from the Database
	public List<Transaction> getAllTransactions() {
		String sql = "SELECT transaction_id, account_number, transaction_type, amount, transaction_reference, transaction_date FROM transactions";
		List<Transaction> transactions = new ArrayList<>();

		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(sql);

			while (result.next()) {
				Transaction transaction = retrieveTransactionFromDatabase(result);
				transactions.add(transaction);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return transactions;
	}
	
	public void updateTransactionInDatabase(Transaction transaction) {
		String sql = "UPDATE transactions SET account_number = ?, transaction_type = ?, amount = ?, transaction_reference"
				+ " WHERE transaction_id = ?";
		
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, transaction.getAccountNumber());
			ps.setString(2, transaction.getTransactionType());
			ps.setDouble(3, transaction.getAmount());
			ps.setString(4, transaction.getTransactionReference().toString());
			ps.setInt(5, transaction.getTransactionId());
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}