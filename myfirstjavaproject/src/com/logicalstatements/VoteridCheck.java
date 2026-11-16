package com.logicalstatements;

import java.util.Scanner;

public class VoteridCheck {

	public static void main(String[] args) {
		
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		
		if(age>=60 && age <=100) {
			System.out.println("Musali");
		}
		else if(age>=30 && age<=60) {
			System.out.println("Adult");
		}
		else if(age>=18 && age<=30) {
			System.out.println("Younger");
		}
		else if(age>=12 && age<=18) {
			System.out.println("Kurratanam");
		}
		else if(age>=5 && age<=12) {
			System.out.println("Pilla Bachha");
		}
		else {
			System.out.println("kid");
		}
		sc.close();


	}

}
