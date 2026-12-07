package com.ExceptionHandling;

import java.util.Scanner;

class InvalidAgeException extends Exception{
	InvalidAgeException(String string){
		super(string);
	}
			
}

class InvalidCibilException extends Exception{
	InvalidCibilException(String message){
		super(message);
	}
}

class InvalidSalException extends Exception{
	InvalidSalException(String message){
		super(message);
	}
}

class LoanEligibility{
	
	int cibil;
	int age;
	double sal;
	
	LoanEligibility(int cibil,int age,double sal){
		this.cibil = cibil;
		this.age = age;
		this.sal = sal;
	}
	
	void validate() throws InvalidAgeException, InvalidCibilException, InvalidSalException {
		if(age<21) {
			throw new InvalidAgeException("Invalid age");
		}
		
		if(cibil<750) {
			throw new InvalidCibilException("Cibil score is less");
		}
		
		if(sal<25000) {
			throw new InvalidSalException("Sal is less");
		}
	}
	
	
}

public class CustomException {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		
		System.out.println("Enter your cibil Score :");
		int cibil = sc.nextInt();
		
		System.out.println("Enter your Salary :");
		double sal = sc.nextDouble();
		
		LoanEligibility l = new LoanEligibility(cibil,age,sal);
		
		try {
			l.validate();
		}catch(InvalidAgeException e) {
			e.printStackTrace();
			
		}catch(InvalidCibilException e) {
			e.printStackTrace();
			
		}catch(InvalidSalException e) {
			e.printStackTrace();
			
		}
	}

}
