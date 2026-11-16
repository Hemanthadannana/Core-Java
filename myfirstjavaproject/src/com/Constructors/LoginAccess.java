package com.Constructors;

public class LoginAccess {
	
	String employeName;
	double salary;
	boolean doorpower;
	boolean blocked;
	
	LoginAccess(String employeName,double salary,boolean doorpower,boolean blocked){
		this.employeName = employeName;
		this.salary = salary;
		this.doorpower = doorpower;
		this.blocked = blocked;
		
	}
	
	void checkAccess() {
		boolean result = ((doorpower)&& !(blocked));
		if(result) {
		System.out.println("Emp name :"+employeName);
		System.out.println("Salary :"+salary);
		System.out.println("doorpower :"+doorpower);
		System.out.println("Blocked :"+blocked);
		
		}
		System.out.println(result);
	}
	

	public static void main(String[] args) {
		
		LoginAccess l = new LoginAccess("Hemanth",35000.00,true,false);
		l.checkAccess();

	}

}
