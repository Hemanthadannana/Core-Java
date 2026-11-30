package com.arrays;

import java.util.Arrays;

//Bubble Sort --> checks the adjecent value if it is greater than then swap
//Rotations are n-1

//Time complexity:
//Worst case :O(n)^2
//Avg case : O(n)^2
//Best case : O(n)

//Space complexity : O(1) bcz we dont use extra variables except temp
public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = { 9, 2, 7, 4, 11, 1};

		System.out.println("Before Sorting");
		System.out.println(Arrays.toString(arr));

		int temp = 0;
		for (int i = 0; i < arr.length - 1; i++) { //n-1 rotations
			for (int j = 0; j < arr.length - 1 ; j++) { //after one rotation if u want to ignore sorted elemets put arr.lenght-1-i
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		System.out.println("After Sorting");
		System.out.println(Arrays.toString(arr));
	}

}
