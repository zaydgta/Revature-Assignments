package com.banking.model;

import com.banking.utility.*;

public class Customer {
	
	// Variables
	private String name;
	private String email;
	private String number;
	private int id;
	
	AccountNumberGenerator ang = new AccountNumberGenerator();
		
	public Customer(){
		this.id = ang.randomNumberGenerator();
	}
	
	public Customer(String name, String email, String number){
		this.name = name;
		this.email = email;
		this.number = number;
		this.id = ang.randomNumberGenerator();
	}
	
	public Customer(String name, String email, String number, int id){
		this.name = name;
		this.email = email;
		this.number = number;
		this.id = id;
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
	
	public String getNumber() {
		return number;
	}
	
	public void setNumber(String number) {
		this.number = number;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void customerInfo() {
		System.out.println("\u001B[94mCustomer Details: \n Name: " + getName() + "\n Email: " + getEmail() + "\n Number: " + getNumber() + "\n ID: " + getId() + "\u001B[0m");
		System.out.println();
	}	
}
