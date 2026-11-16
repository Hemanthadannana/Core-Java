package com.logicalstatements;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n1 = sc.nextInt();
		System.out.println("Enter where you want to print :");
		int n2 = sc.nextInt();
		
		for(int i=1;i<=n2;i++) {
			System.out.println(n1 + " x " + i + " = " + (n1*i));
		}
		sc.close();

	}

}
