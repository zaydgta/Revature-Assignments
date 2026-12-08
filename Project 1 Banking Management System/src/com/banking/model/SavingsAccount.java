package com.banking.model;

public class SavingsAccount extends Account {
	
	public SavingsAccount(int id, String accountType) {
		super(id, "Current");
		this.setBalance(100);
	}
}
