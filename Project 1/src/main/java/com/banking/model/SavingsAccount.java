package com.banking.model;

import java.math.BigDecimal;
import com.banking.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {
	
	private static final BigDecimal minimumBalance = BigDecimal.valueOf(100);
	
	public SavingsAccount(int id, String accountType) {
		super(id, "Savings");
		this.setBalance(BigDecimal.valueOf(100));
	}
	
	@Override
	public void withdraw(BigDecimal amount) throws InsufficientBalanceException{
		if ((this.getBalance().subtract(amount)).compareTo(minimumBalance) < 0) {
			throw new InsufficientBalanceException("Withdrawal amount exceeds the minimum balance of $100");
		} else {
			this.setBalance(this.getBalance().subtract(amount));
		}
	}
}
 