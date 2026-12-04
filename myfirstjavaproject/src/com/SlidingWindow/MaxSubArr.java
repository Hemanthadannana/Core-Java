package com.SlidingWindow;

import java.util.Scanner;

//fixed window size --? max sum sub array

public class MaxSubArr {

	public static void main(String[] args) {
		int[] arr = { 2, 1, 5, 1, 3, 2 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter k value :");
		int k = sc.nextInt();

		int sum = 0;

		for (int i = 0; i < k; i++) {
			sum = sum + arr[i];
		}
		int max = sum;

		for (int i = k; i < arr.length; i++) {
			sum = sum - arr[i-k];
			sum = sum + arr[i];

			if (sum > max) {
				max = sum;
			}
		}
		System.out.println(max);
	}

}
