package com.arrays;

import java.util.Arrays;

//Time complexity : O(n)^2
//Space complexity : O(1)

public class SelectionSort {

	public static void main(String[] args) {
		int[] arr = { 10, 9, 7, 1, 4, 3 };
		
		System.out.println("Before");
		System.out.println(Arrays.toString(arr));

		int temp = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			int minIndex = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
		}
		
		System.out.println("After");
		System.out.println(Arrays.toString(arr));

	}

}
