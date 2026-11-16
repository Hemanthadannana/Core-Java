package com.logicalstatements;

import java.util.Scanner;

public class ForLoop1 {
	
	static void numbers() {
		for(int i=1;i<=10;i++) {
			System.out.print(i+" ");
		}	
	}
	
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		
		int sum = 0;
		for(int i =1;i<n;i++) {
			if(n%i==0) {
				sum+=i;
			}
			
		}
		if(sum==n) {
			System.out.println("Perfect number :"+sum);
		}
		else {
			System.out.println("Not a Perfect ");
		}
		sc.close();
	}

}
