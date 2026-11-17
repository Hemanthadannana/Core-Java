package com.arrays;

public class Test2DArrDemo4 {

	public static void main(String[] args) {
		// here each sub brackets are one row
		int[][] arr = { { 10, 20, 30 }, { 40, 50 }, { 60 }, { 70, 80, 90, 100 } };

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
