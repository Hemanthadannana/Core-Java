package com.logicalstatements;

//WAP to find Magic Number --> sum the given number individual digits until the single number
//ex: 1234 --> 1+2+3+4 = 10 -->1+0 = 1 

import java.util.Scanner;

public class WhileMagicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		
		int sum = 0;
		int r = 0;
		while(n>0) {
			r = n%10;
			n = n/10;
			sum = sum+r;
						
		}
		System.out.println(sum);
		if(sum>0) {
			int sum1 = 0;
			int r1 = 0;
			while(sum>0) {
				r1 = sum%10;
				sum = sum/10;
				sum1 = sum1+r1;
			}
			System.out.println(sum1);
			
			if(sum1==1) {
				System.out.println("Magic Number");
			}else {
				System.out.println("Not a Magic Number");
			}
		}
		
	
		
		}
		
		
		
	}


