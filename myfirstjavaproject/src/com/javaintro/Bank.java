package com.javaintro;

public class Bank {
	
	String Acholder;
	long Acnumber;
	double Balance;
	
	static long AccountNumber = 12010010L;
	
	void createAccount(String name,double balance) {
		Acholder = name;
		Balance = balance;
		Acnumber = AccountNumber;
		AccountNumber++;
		
	}
	
	
	void display() {
		System.out.println("AccountholderName: "+Acholder);
		System.out.println("Balance: "+Balance);
		System.out.println("Accountnumber: "+Acnumber);
	}
	
	
	public static void main(String[] args) {
		Bank b = new Bank();
		Bank b1 = new Bank();
		Bank b2 = new Bank();
		
		b.createAccount("Hemanth",35000);
		b1.createAccount("Vinod",40000);
		b2.createAccount("Ram",30000);
		
		b.display();
		b1.display();
		b2.display();
		
		

	}

}
