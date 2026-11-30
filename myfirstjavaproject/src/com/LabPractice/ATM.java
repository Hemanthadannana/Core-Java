package com.LabPractice;

public class ATM {

	private int accountNumber;
	private String accountHolder;
	private int pin;
	private double balance;

	public ATM(int accountNumber, String accountHolder, int pin, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.pin = pin;
		this.balance = balance;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolder() {
		return accountHolder;
	}

	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	
	
	public static void main(String[] args) {

	}

}
