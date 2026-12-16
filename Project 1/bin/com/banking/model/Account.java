package com.banking.model;
import java.util.Random;

public class Account {
	
	// Variables
	private int id;
	private int accountType;
	private int accountNumber;
	private int balance = 0;
	
	public Account (int id, int accountType){
		this.id = id;
		this.accountType = accountType; 
				
		Random random = new Random();
		accountNumber = random.nextInt(500000);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccountType() {
		
		if (accountType == 1) {
			return "Current";
		} else {
			return "Savings";
		}
	}

	public void setAccountType(int accountType) {
		this.accountType = accountType;
	}

	public int getAccountNumber() {
		return accountNumber;
	}
	
	public void accountInfo() {
		System.out.println("Account created with: \n Customer ID: " + getId() + "\n Account Type: " + getAccountType() + "\n Account Number: " + getAccountNumber());
		System.out.println();
	}	
	
	public void setBalance(int balance) {
		this.balance = balance;
	}

	public int getBalance() {
		return balance;
	}
	
	public void withdraw(int amount) {
		this.balance = this.balance - amount;
	}
	
	public void deposit(int amount) {
		this.balance = this.balance + amount;
	}
	
	public void balanceInfo() {
		System.out.println("Current balance is: " + this.getBalance());
	}
}
