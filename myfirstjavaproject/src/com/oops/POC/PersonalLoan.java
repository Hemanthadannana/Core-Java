package com.oops.POC;

import java.util.Scanner;

//child class 
public class PersonalLoan extends Loan {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Welcome to personal Loan Banking:");
		PersonalLoan p = new PersonalLoan();

		double sal = p.getEmployeSal();
		int cibil = p.getCibilScore();

		if (sal >= 100000.00 && cibil >= 500 && cibil <= 900) {
			System.out.println("Lets check more details:");

			if (p.isAdharValid() && p.isPanValid() && p.isPhoneValid()) {
				System.out.println("Congratulation !! your loan got approved !");
				System.out.println("Your loan rate of interest is :" + p.getROI());
			} else {
				System.out.println("something went wrong with your details:");
			}

		} else {
			System.err.println("Your Loan got rejected !!");
		}

	}
	
	

	

}
