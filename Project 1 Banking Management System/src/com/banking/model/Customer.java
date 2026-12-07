package com.banking.model;

public class Customer {
	
	// Variables
	private String name;
	private String email;
	private long number;
	private static int id;
		
	public Customer (String name, String email, long number){
		this.id = id; //Fix why id is incrementing for every customer object
		id++;
		this.name = name;
		this.email = email;
		this.number = number;
	}

	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public int getId() {
		return id;
	}
	
	public void customerInfo() {
		System.out.println("\u001B[94mCustomer Details: \n Name: " + getName() + "\n Email: " + getEmail() + "\n Number: " + getNumber() + "\n ID: " + getId() + "\u001B[0m");
		System.out.println();
	}	
}
