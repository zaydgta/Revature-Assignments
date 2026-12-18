package com.banking.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DBConnection {
	
	private static final Logger logger = LoggerFactory.getLogger(DBConnection.class);

	public Connection getConnection() {
		Properties properties = new Properties();

		try (InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties")) {
			if (input == null) {
				logger.error("Database configuration file db.properties was not found");
				return null;
			}

			properties.load(input);

			String dbURL = properties.getProperty("db.url");
			String dbUsername = properties.getProperty("db.username");
			String dbPassword = properties.getProperty("db.password");

			if (dbURL == null || dbUsername == null || dbPassword == null) {
				logger.error("One or more database properties are missing");
				return null;
			}

			Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
			
			logger.info("Database connection established successfully");
			return conn;

		} catch (IOException e) {
			logger.error("Failed to read db.properties", e);
		} catch (SQLException e) {
			logger.error("Failed to establish database connection", e);
		}
		
		return null;
	}
}
