package com.banking.operations;

import java.sql.*;
import java.util.*;
import com.banking.database.*;
import com.banking.model.*;

public class BankingOperations {
	
	DBConnection dbc = new DBConnection();
	Connection conn = dbc.getConnection();
	
	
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
	private Customer customerMapRow(ResultSet result) throws SQLException {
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
				Customer customer = customerMapRow(result);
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

	// Converts Account object to Database object
	public void sendToDatabase(Account account) {
		
		String sql = "INSERT INTO accounts(customer_id, account_type, account_number, balance) VALUES (?, ?, ?, ?)";
		
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setLong(1, account.getId());
			ps.setString(2, account.getAccountType());
			ps.setLong(3, account.getAccountNumber());
			ps.setDouble(4, account.getBalance());
			ps.executeUpdate();
				
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Converts Database object to Account object
	private Account accountMapRow(ResultSet result) throws SQLException {
		Account account = new Account();
		account.setId(result.getInt("customer_id"));
		account.setAccountType(result.getString("account_type"));
		account.setAccountNumber(result.getInt("account_number"));
		account.setBalance(result.getInt("balance"));
		return account;
	}
	
	public List<Account> getAllAccounts() {
		String sql = "SELECT account_number, customer_id, account_type, balance FROM accounts";
		List<Account> accounts = new ArrayList<>();
	
		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(sql);
	
			while (result.next()) {
				Account account = accountMapRow(result);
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
			ps.setLong(4, account.getId());
			ps.setString(1, account.getAccountType());
			ps.setLong(2, account.getAccountNumber());
			ps.setDouble(3, account.getBalance());
			ps.executeUpdate();
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
/*
	public void updateFirstName(long id, String firstName) {
		String sql = "UPDATE users SET firstName=? WHERE id = ?";
		
		try (Connection conn = getConnection();
			PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setString(1, firstName);
			statement.setLong(2, id);
			statement.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	

	public void updateLastName(long id, String lastName) {
		String sql = "UPDATE users SET lastName=? WHERE id = ?";
		
		try (Connection conn = getConnection();
			PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setString(1, lastName);
			statement.setLong(2, id);
			statement.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void updateEmail(long id, String email) {
		String sql = "UPDATE users SET email=? WHERE id = ?";
		
		try (Connection conn = getConnection();
			PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setString(1, email);
			statement.setLong(2, id);
			statement.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void updateUser(long id, long newId, String firstName, String lastName, String email) {
		
		this.updateFirstName(id, firstName);
		this.updateLastName(id, lastName);
		this.updateEmail(id, email);
		this.updateUserId(id, newId);
	}
	
	public void deleteUser(long id) {
		String sql = "DELETE FROM users WHERE id = ?";
		
		try (Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql)) {
				statement.setLong(1, id);
				statement.executeUpdate();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}
	
	public void printMetaData() {
	    final String sql = "SELECT id, email, firstname, lastname FROM users WHERE id = 1";
	
	    try (
	        Connection conn = getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	    ) {
	        try (ResultSet res = ps.executeQuery()) {
	            ResultSetMetaData meta = res.getMetaData();
	            int n = meta.getColumnCount();
	            for(int i = 1; i <= n; i++) {
	                System.out.println("Column label: " + meta.getColumnLabel(i));
	                System.out.println("Column Name: " + meta.getColumnName(i));
	                System.out.println("Column Type: " + meta.getColumnTypeName(i));
	                System.out.println();
	            }
	        } catch( SQLException e) {
	            e.printStackTrace();
	        }
	
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	*/
		
		
}
