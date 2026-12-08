package com.banking.utility;

import java.util.*;

public class InputUtility {
	
	private Scanner sc = new Scanner(System.in);
	
	public int intInput() {
		int temp = sc.nextInt();
		sc.nextLine();
		return temp;
	}

	public long longInput() {
		long temp = sc.nextLong();
		sc.nextLine();
		return temp;
	}
	
	public double doubleInput() {
		double temp = sc.nextDouble();
		sc.nextLine();
		return temp;
	}
	
	public String stringInput() {
		return sc.nextLine();
	}
}