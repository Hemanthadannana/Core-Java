package com.logicalstatements;

import java.util.Scanner;

public class SwitchPoc {

	public static void main(String[] args) {
		
		String yn = "";
		
		Scanner sc = new Scanner(System.in);
		
//		System.out.println("Enter fruit item :");
//		String fruits = sc.next();
//		
//		double totalCost = 0;
		
		
		do {
			
			System.out.println("Enter fruit item :");
			String fruits = sc.next();
			
			double totalCost = 0;
			
			switch(fruits){
			
			case "mango" ->{
				System.out.println("Mango per KG is 90 Rs.");
				double mangoPrice = 90;
				totalCost = mangoPrice + totalCost;
				
			}
			
			case "apple" ->{
				System.out.println("Apple per KG is 100 Rs.");
				double applePrice = 100;
				totalCost = applePrice+totalCost;
			}
			
			case "muskMillon" ->{
				System.out.println("Musk Millon per KG is 70 Rs.");
				double muskMillonPrice = 70;
				totalCost = muskMillonPrice+totalCost;
			}
			
			case "goa" ->{
				System.out.println("Goa per KG is 80 Rs.");
				double goaPrice = 80;
				totalCost = goaPrice+totalCost;
			}
			
			case "banana" ->{
				System.out.println("Banana per Dajan is 65 Rs.");
				double bananaPrice = 65;
				totalCost = bananaPrice+totalCost;
			}
			default -> System.out.println("Invalid fruit");
		
				
			}
			System.out.println("Total cost : Rs."+totalCost);
			System.out.println("Do you want to continue..? if yes click y,if no click n");
			yn = sc.next();
			
		
		}while(yn.equalsIgnoreCase("y"));
			
		
		
			
			
		
		
		
	}

}
