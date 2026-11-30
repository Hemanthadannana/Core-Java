package com.GUT;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

		int[] arr = { 20, 10, 40, 70 };

		int temp = 0;
		for (int i = 0; i < arr.length-1; i++) {
			int minIndex = i;

			for (int j = i+1; j < arr.length-1; j++) {
				if (arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			temp = arr[minIndex];
			arr[minIndex] = arr[i];
			arr[i] = temp;

		}
		System.out.println(Arrays.toString(arr));
		
		for(int a:arr) {
			System.out.print(a + " ");
		}

	}

}
