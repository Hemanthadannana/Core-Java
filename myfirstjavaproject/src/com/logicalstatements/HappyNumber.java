package com.logicalstatements;

import java.util.Scanner;

//Happy Number --> sum of square of its individual digits until it becomes 1 and 4
// 19 --> 1^2 + 9^2 = 82 --> 8^2+2^2 = 68 -->6^2+8^2 = 100 --> 1^2 +0^2+0^2 = 1

public class HappyNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = sc.nextInt();  //19
		
		
		while(n!=1 && n!=4) {
			int sum = 0;
			while(n>0) {
				int r = n%10;
				sum = sum+r*r;
				n = n/10;
			}
			n = sum;
			
		}
		if(n==1) 
			System.out.println("Happy ");
		
		else {
			System.out.println("Sad");
		}
		sc.close();
		
		
	}

}
