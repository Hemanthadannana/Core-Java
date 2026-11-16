package com.logicalstatements;

import java.util.Scanner;

public class ForPrimeNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number where u want to print");
		int n = sc.nextInt();
	
		
		for(int i = 0;i<=n;i++) {
			if(isPrime(i)) {
				System.out.println(i);
			}
		}
		sc.close();

	}
	static boolean isPrime(int n) {
		boolean status = true;
		if(n==0||n==1) {
			return false;
		}
		
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				status = false;
				break;
			}
		}
		return status;
		
	}

}
