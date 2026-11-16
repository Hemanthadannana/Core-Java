package com.Constructors;

public class BankAccount {
	
    long accountNumber;
    String accountHolderName;
    double balance;
    String branch;
    
    BankAccount(long accountNumber,String accountHolderName,double balance,String branch){
    	this.accountNumber = accountNumber;
    	this.accountHolderName = accountHolderName;
    	this.balance = balance;
    	this.branch = branch;
    	
    }
    
    BankAccount(BankAccount b,double balance,String branch){
    	this.accountNumber = b.accountNumber;
    	this.accountHolderName = b.accountHolderName;
    	this.balance = balance;
    	this.branch = branch;
    }

	public static void main(String[] args) {
		
		BankAccount b1 = new BankAccount(419380228,"Hemanth",7000,"Ranasthalam");
		b1.display();
		
		BankAccount b2 = new BankAccount(b1,1500,"Switz");
		b2.display();
		
		
		
		

	}
	
	void display() {
		System.out.println("Account Number :"+accountNumber);
		System.out.println("Account Holder :"+accountHolderName);
		System.out.println("Account Balance :"+balance);
		System.out.println("Branch :"+branch);
		System.out.println("------------------------------");
	}

}
