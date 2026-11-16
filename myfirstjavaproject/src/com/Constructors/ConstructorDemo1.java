package com.Constructors;

public class ConstructorDemo1 {
	
	String employeName;
	double salary;
	String companyName;
	
	ConstructorDemo1(String employeName,double salary,String companyName){
		this.employeName = employeName;
		this.salary = salary;
		this.companyName = companyName;
		
	}

	public static void main(String[] args) {
		
		ConstructorDemo1 c = new ConstructorDemo1("Vinod",35000.00,"Nvidia");
		c.display();
		ConstructorDemo1 c1 = new ConstructorDemo1("Hemanth",35000.00,"Deloitte");
		c1.display();

	}
	void display() {
		System.out.println("Name :"+employeName);
		System.out.println("Sal :"+salary);
		System.out.println("Company :"+companyName);
		System.out.println("----------------------");
	}

}
