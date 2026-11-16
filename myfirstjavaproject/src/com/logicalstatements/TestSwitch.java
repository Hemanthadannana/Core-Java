package com.logicalstatements;

import java.util.Scanner;

public class TestSwitch {
	
	
	public static void main(String[] args) {
		
		String yn = "";
		
		Scanner sc = new Scanner(System.in);
		
		
		
		do {
			
			
			System.out.println("Enter a value :");
			int a1 = sc.nextInt();
			
			System.out.println("Enter b value :");
			int a2 = sc.nextInt();
			
			System.out.println("Enter operator symbol :");
			String sym = sc.next();
			
			double result = 0;
			
			switch(sym) {
			
			case "+" -> {
				result = a1+a2;
				
			}
			
			case "-"  -> {
				result = a1-a2;
			}
			
			case "*"  -> {
				result = a1*a2;
			}
			
			case "%"  -> {
				result = a1%a2;
			}
			
			case "/"  -> {
				result = a1/a2;
			}
			
			default -> System.out.println("Invalid");
				
				

		}
			System.out.println("Resulted value is :"+result);
			System.out.println("Do you want to continue..? if yes click y,if no click n");
			yn = sc.next();
		}while(yn.equalsIgnoreCase("y"));
		
		System.out.println("Exit ");
		
		sc.close();

}
}
