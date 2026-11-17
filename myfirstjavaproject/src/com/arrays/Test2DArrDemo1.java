package com.arrays;

import java.util.Arrays;

//in 2 dimensinal array it have rows and columns
//              0  1 2
//matrix type 0|10,20,30
//			  1|40,50,60

//		Time complexity of 2D array is O(n)^2	  

public class Test2DArrDemo1 {

	public static void main(String[] args) {

		int arr[][] = new int[2][3];

		// System.out.println(arr.length); // rows enni vunte ade length so 2
		// System.out.println(arr[0].length); // 3

		arr[0][0] = 10;
		arr[0][1] = 20;
		arr[0][2] = 30;

		arr[1][0] = 40;
		arr[1][1] = 50;
		arr[1][2] = 60;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");

			}
			System.out.println();
		}
		
		
		//for each loop 
		
		//in for each here 2d array converet to 1d array and then normal value
		for (int[] a1 : arr) {
			for (int a : a1) {
				System.out.print(a + " ");
			}
			System.out.println();

		}

	}

}
