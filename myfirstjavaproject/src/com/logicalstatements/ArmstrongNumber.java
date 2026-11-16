package com.logicalstatements;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		
		int sum = 0;
		int r = 0;
		
		int count = 0;
		int temp = n;
		int original = n;
		
		while(n>0) {
			r = n%10;
			count++;
			n = n/10;
		}
		
		while(temp>0) {
			r = temp%10;
			sum = (int) (sum + (Math.pow(r,count)));
			temp = temp/10;
		}
//		System.out.println(sum);
		
		if(sum==original) {
			System.out.println("Armstrong Number");
		}
		else {
			System.out.println("Not a Armostrong");
		}
		sc.close();
	}

}
