package com.oops.POC;

import java.util.Scanner;

//parent class
public class Loan {
	
	static Scanner sc = new Scanner(System.in);
	
	double getEmployeSal() {
		System.out.println("Enter employe salary: ");
		double sal = sc.nextDouble();
		return sal;
	}

	int getCibilScore() {
		System.out.println("Enter your cibil score:");
		int cibil = sc.nextInt();
		return cibil;
	}

	double getROI() {
		double roi = 14.0;

		int cibil = getCibilScore();

		if (cibil > 800 && cibil <= 900) {
			System.out.println("Excellent");
			roi = roi - 5;
		} else if (cibil > 760 && cibil <= 800) {
			System.out.println("Very Good");
			roi -= 4;
		} else if (cibil > 700 && cibil <= 760) {
			System.out.println("Good");
			roi -= 3;
		} else if (cibil > 650 && cibil <= 700) {
			System.out.println("Ok");
			roi -= 1;
		} else if (cibil > 600 && cibil <= 650) {
			System.out.println("Poor");
		} else {
			System.out.println("Invalid cibil score");
		}
		return roi;
	}

	boolean isAdharValid() {
		System.out.println("enter your adhar:");
		String adhar = sc.next();
		boolean adharStatus = adhar.matches("[2-9]{1}[0-9]{11}"); //matches is function in string class
		return adharStatus;
	}

	boolean isPanValid() {
		System.out.println("enter your Pan:");
		String pan = sc.next();
		boolean panStatus = pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
		return panStatus;
	}

	boolean isPhoneValid() {
		System.out.println("enter your Phone:");
		String phone = sc.next();
		boolean phoneStatus = phone.matches("[6-9]{1}[0-9]{9}");
		return phoneStatus;
	}

}
