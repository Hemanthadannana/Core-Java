package com.GUT;

import java.util.Scanner;

public class SquareRoot {

	static int squareRoot(int n) {

		int ans = 0;
		for (int i = 1; i <= n; i++) {
			if (i * i <= n) {
				ans = i;
			}
		}
		return ans;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();

		int result = squareRoot(n);
		System.out.println(result);
		
		sc.close();
	}

}
