package com.banking.database;

import java.sql.*;

public class DBConnection {
	
	public Connection getConnection() {
		String dbURL = "jdbc:mysql://localhost:3306/banking_db?useSSL=false";
		String dbUsername = "root";
		String dbPassword = "68258";

		try {
			Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
			
			if (conn != null) {
				return conn;
			} else {
				System.out.println( "Incorrect credentials" );
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
}