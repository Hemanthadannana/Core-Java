package com.GUT;

import java.util.Arrays;
import java.util.Scanner;

//Input:
//arr = [5, 7, 7, 8, 8, 10]
//target = 8
//Output:[3, 4]

public class SearchIndex {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[] arr = { 5, 7, 7, 8, 8, 10 };
		System.out.println("Enter target value: ");
		int target = sc.nextInt();
		
		int[] result = findIndex(arr, target);
		
		System.out.println(Arrays.toString(result));

	}

	static int[] findIndex(int[] arr, int target) {
		int first = -1;
		int last = -1;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == target) {
				if (first == -1) {
					first = i;
				}
				last = i;
			}
		}
		return new int[] { first, last };
	}

}
