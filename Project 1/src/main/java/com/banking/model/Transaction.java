package com.banking.model;

import java.util.UUID;
import java.util.stream.Stream;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class Transaction {
		
	// Variables
	private int transactionId;
	private int accountNumber;
	private String transactionType;
	private BigDecimal amount;
	private UUID transactionReference;
	private Timestamp transactionDate;
	private String customerName;
	
	public Transaction(int accountNumber, String transactionType, BigDecimal amount, UUID transactionReference) {
		this.accountNumber = accountNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionReference = transactionReference;
	}
	
	public Transaction(int accountNumber, String transactionType, BigDecimal amount) {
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
	
	public BigDecimal getAmount() {
		return amount;
	}
	
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
	public UUID getTransactionReference() {
		return transactionReference;
	}
	
	public void setTransactionReference(UUID transactionReference) {
		this.transactionReference = transactionReference;
	}
	
	public Timestamp getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Timestamp transactionDate) {
		this.transactionDate = transactionDate;
	}
	
	public String getCustomerName() {
	    return customerName;
	}

	public void setCustomerName(String customerName) {
	    this.customerName = customerName;
	}

	public void transactionInfo() {
		Stream.of(this).map(t -> String.format(
				"\u001B[94m| %-21s |    %-12s  | %-18s | %-36s | %n",
				t.getTransactionDate(),
				t.getTransactionType(),
				"$" + t.getAmount().abs(),
				t.getTransactionReference()
				)).forEach(System.out::print);
	    System.out.println("+-----------------------+------------------+--------------------+--------------------------------------+\u001B[0m");
	}
}