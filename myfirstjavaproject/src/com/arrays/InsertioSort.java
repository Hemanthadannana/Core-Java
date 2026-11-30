package com.arrays;

import java.util.Arrays;

public class InsertioSort {

	public static void main(String[] args) {

		int[] arr = { 5, 3, 4, 1, 2 };

		for (int i = 1; i < arr.length; i++) {

			int key = arr[i]; // 3       Assume first element already sort 

			int j = i-1;     // 0-->5       check 5>3  true then 5 shift to right here j is like temparory 

			while (j >= 0 && arr[j] > key) {

				arr[j + 1] = arr[j];  // 3 l0 5 pettam so--> 5 5 4 1 2 

				j--;             //j = -1
			}

			arr[j + 1] = key;    // so increase 0 lo 3 pettam 
		}
		System.out.println(Arrays.toString(arr));
	}

}
