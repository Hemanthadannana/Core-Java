package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

//print prime numbers form an array
public class TestReadingElements {

	static boolean isPrime(int n) {
		boolean status = true;
		
		if(n==0||n==1) {
			return false;
		}

		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}

		return status;

	}

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size :");
		int size = sc.nextInt();
		int[] arr = new int[size];

		System.out.println("enter elements: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		for (int i = 0; i < arr.length; i++) {
			if (isPrime(arr[i])) {
				System.out.print(arr[i] + " ");
			}
		}
	}

}
