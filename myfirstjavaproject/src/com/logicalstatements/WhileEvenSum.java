package com.logicalstatements;

import java.util.Scanner;

public class WhileEvenSum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		
		int sum = 0;
		int r = 0;
		int count = 0;
		
		
		while(n>0) {
			r = n%10;
			count++;
			n = n/10;
			if(count%2==0) {
				sum+=r;
			}
			
		}
		System.out.println(sum);
		sc.close();
	}

}
