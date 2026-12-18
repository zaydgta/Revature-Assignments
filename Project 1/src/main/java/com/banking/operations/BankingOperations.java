package com.banking.operations;

import java.sql.*;
import java.sql.Date;
import java.util.*;
import com.banking.database.*;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;
import java.time.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankingOperations {
	
	private static final Logger logger = LoggerFactory.getLogger(BankingOperations.class);
	
	public Connection conn;
	
	// Regular constructor database
	public BankingOperations() {
	    DBConnection dbc = new DBConnection();
	    conn = dbc.getConnection();
	}
	
	// Mockito constructor database
	public BankingOperations(Connection conn) {
	    this.conn = conn;
	}
	
	// Customer
	// Converts Customer object to Database object
	public void sendToDatabase(Customer customer) throws SQLException {
				
		String sql = "INSERT INTO customers(customer_name, email, phone, customer_id) VALUES (?, ?, ?, ?)";
					
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, customer.getName());
			ps.setString(2, customer.getEmail());
			ps.setString(3, customer.getNumber());
			ps.setInt(4, customer.getId());
			
			if (ps.executeUpdate() != 1) {
				throw new SQLException("Customer insert failed");
	        }
			logger.info("Customer record inserted successfully");
		}
	}
	
	// Converts Database object to Customer object
	private Customer retrieveCustomerFromDatabase(ResultSet result) throws SQLException {
		Customer customer = new Customer();
		customer.setId(result.getInt("customer_id"));
		customer.setEmail(result.getString("email"));
		customer.setNumber(result.getString("phone"));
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
			logger.info("Retrieved {} customer records from the database", customers.size());
			
		} catch (SQLException e) {
			logger.error("Failed to retrieve customer records from the database", e);
			e.printStackTrace();
		}

		return customers;
	}
	
	public void updateCustomerInDatabase(Customer customer) throws SQLException {
		String sql = "UPDATE customers SET customer_name = ?, email = ?, phone = ? WHERE customer_id = ?";
		
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, customer.getName());
			ps.setString(2, customer.getEmail());
			ps.setString(3, customer.getNumber());
			ps.setInt(4, customer.getId());
			
			if (ps.executeUpdate() != 1) {
				throw new SQLException("Customer update failed");
	        }
			logger.info("Customer record updated successfully");
		}
	}
	
	// Account
	// Converts Account object to Database object
	public void sendToDatabase(Account account) throws SQLException {
		
		String sql = "INSERT INTO accounts(customer_id, account_type, account_number, balance, created_date) VALUES (?, ?, ?, ?, ?)";
		
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1, account.getId());
			ps.setString(2, account.getAccountType());
			ps.setInt(3, account.getAccountNumber());
			ps.setBigDecimal(4, account.getBalance());
			ps.setDate(5, Date.valueOf(LocalDate.now()));
			
			if (ps.executeUpdate() != 1) {
				throw new SQLException("Account insert failed");
	        }
			logger.info("Account record inserted successfully");
		}
	}
	
	// Converts Database object to Account object
	private Account retrieveAccountFromDatabase(ResultSet result) throws SQLException, InvalidAccountException {
		
		Account account;
		String accountType = result.getString("account_type");
		
		if (accountType.equals("Current")) {
			account = new CurrentAccount(result.getInt("customer_id"), accountType);
		} else if (accountType.equals("Savings")) {
			account = new SavingsAccount(result.getInt("customer_id"), accountType);
		} else {
	        throw new InvalidAccountException("Invalid account type: " + accountType);
		}
		
		account.setAccountNumber(result.getInt("account_number"));
		account.setBalance(result.getBigDecimal("balance"));
		return account;
	}
	
	public List<Account> getAllAccounts() {
		String sql = "SELECT account_number, customer_id, account_type, balance FROM accounts";
		List<Account> accounts = new ArrayList<>();
		Account account;
	
		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(sql);
	
			while (result.next()) {
				
				account = retrieveAccountFromDatabase(result);
				accounts.add(account);
			}
			logger.info("Retrieved {} account records from the database", accounts.size());
			
		} catch (SQLException | InvalidAccountException e) {
			logger.error("Failed to retrieve account records from the database", e);
			e.printStackTrace();
		}
	
		return accounts;
	}
	
	public void updateAccountInDatabase(Account account) throws SQLException {
		String sql = "UPDATE accounts SET account_type = ?, account_number = ?, balance = ? WHERE customer_id = ?";
		
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, account.getAccountType());
			ps.setInt(2, account.getAccountNumber());
			ps.setBigDecimal(3, account.getBalance());
			ps.setInt(4, account.getId());
			
			if (ps.executeUpdate() != 1) {
				throw new SQLException("Account update failed");
	        }
			logger.info("Account record updated successfully");
		}
	}
	
	// Transaction
	// Converts Transaction object to Database object
	public void sendToDatabase(Transaction transaction) throws SQLException {
				
		String sql = "INSERT INTO transactions(transaction_id, account_number, transaction_type, amount, transaction_reference, "
				+ "transaction_date) VALUES (?, ?, ?, ?, ?, ?)";
					
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1, transaction.getTransactionId());
			ps.setInt(2, transaction.getAccountNumber());
			ps.setString(3, transaction.getTransactionType());
			ps.setBigDecimal(4, transaction.getAmount());
			
			if (transaction.getTransactionReference() != null) {
			    ps.setString(5, transaction.getTransactionReference().toString());
			} else {
			    ps.setNull(5, Types.VARCHAR);
			}
			
			ps.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now()));			
			
			if (ps.executeUpdate() != 1) {
				throw new SQLException("Transaction insert failed");
	        }
			logger.info("Transaction record inserted successfully");
		}
	}
	
	// Converts Database object to Transaction object
	private Transaction retrieveTransactionFromDatabase(ResultSet result) throws SQLException {
		Transaction transaction = new Transaction();
		transaction.setTransactionId(result.getInt("transaction_id"));
		transaction.setAccountNumber(result.getInt("account_number"));
		transaction.setCustomerName(result.getString("customer_name"));
		transaction.setTransactionType(result.getString("transaction_type"));
		transaction.setAmount(result.getBigDecimal("amount"));
		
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
		String sql = """
		        SELECT c.customer_name, a.account_number, t.transaction_id, t.transaction_type, t.amount,
		            t.transaction_reference, t.transaction_date
		        FROM transactions t
		        LEFT JOIN accounts a
		            ON t.account_number = a.account_number
		        LEFT JOIN customers c
		            ON a.customer_id = c.customer_id
		        ORDER BY t.transaction_id ASC
		        """;
		List<Transaction> transactions = new ArrayList<>();

		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(sql);

			while (result.next()) {
				Transaction transaction = retrieveTransactionFromDatabase(result);
				transactions.add(transaction);
			}
			logger.info("Retrieved {} transaction records from the database", transactions.size());
			
		} catch (SQLException e) {
			logger.error("Failed to retrieve transaction records from the database", e);
			e.printStackTrace();
		}

		return transactions;
	}
	
	public void updateTransactionInDatabase(Transaction transaction) throws SQLException {
		String sql = "UPDATE transactions SET account_number = ?, transaction_type = ?, amount = ?, transaction_reference = ?"
				+ " WHERE transaction_id = ?";
		
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1, transaction.getAccountNumber());
			ps.setString(2, transaction.getTransactionType());
			ps.setBigDecimal(3, transaction.getAmount());
			ps.setString(4, transaction.getTransactionReference().toString());
			ps.setInt(5, transaction.getTransactionId());
			
			if (ps.executeUpdate() != 1) {
	            throw new SQLException("Transaction update failed");
	        }
			logger.info("Transaction record updated successfully");
		}
	}
}
