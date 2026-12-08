package com.banking.model;

import java.util.UUID;

public class Transaction {
		
	// Variables
	private int transactionId;
	private int accountNumber;
	private String transactionType;
	private double amount;
	private UUID transactionReference;
	
	public Transaction(int accountNumber, String transactionType, double amount, UUID transactionReference) {
		this.accountNumber = accountNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionReference = transactionReference;
	}
	
	public Transaction(int accountNumber, String transactionType, double amount) {
		this.accountNumber = accountNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionReference = UUID.randomUUID();
	}
	
	public Transaction(){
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
	
	public UUID getTransactionReference() {
		return transactionReference;
	}
	
	public void setTransactionReference(UUID transactionReference) {
		this.transactionReference = transactionReference;
	}
	
	public void transactionInfo() {
		System.out.println("\u001B[94mTransaction Details: \n Transaction ID: " + getTransactionId() + 
				"\n Account Number: " + getAccountNumber() + "\n Transaction Type: " + getTransactionType() + 
				"\n Amount: " + getAmount() + "\n Transaction Reference: " + getTransactionReference() + "\u001B[0m");
		System.out.println();
	}
}
