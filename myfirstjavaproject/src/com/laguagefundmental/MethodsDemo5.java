package com.laguagefundmental;
import java.util.Scanner;

public class MethodsDemo5 {
	
	static void check(int age) {
		if (age>=18) {
			System.out.println("Eligible");
		}
		else {
			System.out.println("Not eligible");
		}
	}
	
	static void numbers(int n) {
		for(int i = 1;i<=n;i++) {
			System.out.println(i);
		}
	}
	
	static void stars(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	static void diamond(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
//	---------------------------------------------
	int add() {
		int a = 10;
		int b = 30;
		return a+b;
	}

	public static void main(String[] args) {
		
		MethodsDemo5 d = new MethodsDemo5();
		
		Scanner sc = new Scanner(System.in);
		
//		System.out.println("Ente age :");
//		int age = sc.nextInt();
//		check(age);
//		
//		System.out.println("Enter number :");
//		int n = sc.nextInt();
//		numbers(n);
		
//		System.out.println("enter n :");
//		int n1 = sc.nextInt();
//		stars(n1);
		
//		System.out.println("Enter n :");
//		int n2 = sc.nextInt();
//		diamond(n2);
		
		int result = d.add();
		System.out.println(result);
		

		
//		int a = 33;
//		
//		if (a > 10) {
//		    System.out.println("A");
//		}
//
//		if (a > 5) {
//		    System.out.println("B");
//		}

	}

}
