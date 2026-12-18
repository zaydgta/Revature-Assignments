package com.banking.model;

import java.math.BigDecimal;
import com.banking.utility.*;
import com.banking.exception.InsufficientBalanceException;

public class Account {
	
	// Variables
	private int id;
	private String accountType;
	private int accountNumber;
	private BigDecimal balance = BigDecimal.ZERO;
	
	AccountNumberGenerator ang = new AccountNumberGenerator();
	
	public Account(){
		this.accountNumber = ang.randomNumberGenerator();
	}
	
	public Account(int id, String accountType){
		this.id = id;
		this.accountType = accountType; 
				
		this.accountNumber = ang.randomNumberGenerator();
	}
	
	public Account(int id, String accountType, int accountNumber, BigDecimal balance){
		this.id = id;
		this.accountType = accountType; 
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public int getAccountNumber() {
		return accountNumber;
	}
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public BigDecimal getBalance() {
		return balance;
	}
	
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
	
	public void accountInfo() {
		System.out.println("\u001B[94mAccount created for: \n Customer ID: " + getId() + "\n Account Type: " + getAccountType() + "\n Account Number: " + getAccountNumber() + "\u001B[0m");
	}	
	
	public void deposit(BigDecimal amount) {
		this.balance = this.balance.add(amount);
	}
	
	public void withdraw(BigDecimal amount) throws InsufficientBalanceException {
		this.balance = this.balance.subtract(amount);
	}
	
	public void balanceInfo() {
		System.out.println("Current balance is: " + this.getBalance());
	}
}
