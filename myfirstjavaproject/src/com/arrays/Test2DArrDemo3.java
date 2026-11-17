package com.arrays;

// Array of arrays called Jaggged array
// Jagged array--> means in column we have different number of elements

public class Test2DArrDemo3 {

	public static void main(String[] args) {
		int[][] arr = new int[2][]; //rows 2 -- 0 1
		
		arr[0] = new int[3]; //  row 1 lo 3 elements
		arr[1] = new int[2]; // row 2 lo 2 elements
		
		arr[0][0] = 10;
		arr[0][1] = 20;
		arr[0][2] = 30;
		
		arr[1][0] = 40;
		arr[1][1] = 50;
		
		System.out.println(arr);
		
		for(int[] numbers:arr) {
			for(int n:numbers) {
				System.out.print(n + " ");
				
			}
			System.out.println();
			
		}
		
		
		
		
	}

}
