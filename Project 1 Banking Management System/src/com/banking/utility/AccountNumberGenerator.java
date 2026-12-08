package com.banking.utility;

import java.util.Random;

public class AccountNumberGenerator {
	
	public int randomNumberGenerator() {
		Random random = new Random();
		return random.nextInt(500000);
	}
}