package com.logicalstatements;

import java.util.Scanner;

///  % gives last number
///  / removes last number

public class ForCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		
		int sum = 0;
		int count = 0;
		for(int i = 0;i<n;n = n/10) {
			if(n%2==0) {
				int rev = n%10;  
				count++;
			}
			int r = n%10;
			sum = sum+r;
		
		}
		System.out.println("Sum :"+sum);
		System.out.println("Even count:"+count);
		sc.close();
	}

}
