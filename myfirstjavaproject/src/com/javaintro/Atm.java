package com.javaintro;

public class Atm {
	static String bankName = "SBI";
	
	int accountNumber;
	int balance;
	
	void deposit() {
		balance = balance+500;
		System.out.println("After deposit :"+balance);
		
	}
	
	void withdraw() {
		balance = balance-1000;
		System.out.println("Afterwithdrawlamount :"+balance);
		
		
	}
	
	void checkbalance() {
		System.out.println("AvailableBalance :"+balance);	
		
		
	}

	public static void main(String[] args) {
		Atm  h = new Atm();
		h.balance = 7000;
		h.checkbalance();
		h.deposit();
		h.withdraw();
		h.checkbalance();
	
		

	}

}
