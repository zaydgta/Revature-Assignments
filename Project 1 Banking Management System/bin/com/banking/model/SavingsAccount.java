package com.banking.model;

public class SavingsAccount extends Account {
	
	public SavingsAccount(int id, int accountNumber) {
		super(id, 1);
		this.setBalance(100);
	}
}
