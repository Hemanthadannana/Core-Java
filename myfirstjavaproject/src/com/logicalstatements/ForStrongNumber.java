package com.logicalstatements;

import java.util.Scanner;

/// Strong number --> sum of factorials of individual digits == original number
/// ex: 145 --> 1 factorial + 4 factorial + 5 factorial == 145

public class ForStrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();

		int sum = 0;
		for (int i = n; i > 0; i = i / 10) {   //145
			int fact = 1;

			int r = i % 10;
			for (int j = 1; j <= r; j++) {
				fact = fact * j;
			}
			sum += fact;
	}
		System.out.println("Sum is :"+sum);
		
		if(sum==n) 
			System.out.println("The given Number is Strong Number :"+n);
		
		else 
			System.out.println("Not a Strong Number");
		
		
		sc.close();



	}

}
