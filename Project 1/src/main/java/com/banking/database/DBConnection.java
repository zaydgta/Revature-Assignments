package com.banking.database;

import java.sql.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DBConnection {
	
	private static final Logger logger = LoggerFactory.getLogger(DBConnection.class);

	public Connection getConnection() {
		String dbURL = "jdbc:mysql://localhost:3306/banking_db?useSSL=false";
		String dbUsername = "root";
		String dbPassword = "68258";

		try {
			Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
			
			if (conn != null) {
				logger.info("Database connection established successfully");
				return conn;
			} else {
				logger.error("Incorrect database credentials");
				System.out.println( "Incorrect credentials" );
			}
			
		} catch (SQLException e) {
			logger.error("Failed to establish database connection", e);
			e.printStackTrace();
		}
		
		return null;
	}
	
}