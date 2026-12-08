package com.banking.model;

public class Transaction {
		
	// Variables
	private int transactionId;
	private int accountNumber;
	private String transactionType;
	private double amount;
	private String transactionReference;
	
	public Transaction(int transactionId, int accountNumber, String transactionType, 
						double amount, String transactionReference) {
		this.transactionId = transactionId;
		this.accountNumber = accountNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionReference = transactionReference;
	}
	
	public int getTransactionId() {
		return transactionId;
	}
	
	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}
	
	public int getAccountNumber() {
		return accountNumber;
	}
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public String getTransactionType() {
		return transactionType;
	}
	
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	
	public double getAmount() {
		return amount;
	}
	
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	public String getTransactionReference() {
		return transactionReference;
	}
	
	public void setTransactionReference(String transactionReference) {
		this.transactionReference = transactionReference;
	}
	
	public void transactionInfo() {
		System.out.println("\u001B[94mTransaction Details: \n Transaction ID: " + getTransactionId() + 
				"\n Account Number: " + getAccountNumber() + "\n Transaction Type: " + getTransactionType() + 
				"\n Amount: " + getAmount() + "\n Transaction Reference: " + getTransactionReference() + "\u001B[0m");
		System.out.println();
	}
}
