package com.banking.utility;

import java.util.*;

public class AccountNumberGenerator {
	
	public int randomNumberGenerator() {
		Random random = new Random();
		return random.nextInt(999999);
	}
}