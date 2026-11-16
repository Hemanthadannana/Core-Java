package com.laguagefundmental;

import java.util.Arrays;

//WAP for finding sum & avg of all numbers in array

public class Tgh {

	public static void main(String[] args) {
		
		
//		int[] numbers = {-5,20,30};
//		System.out.println(numbers);
//		
//		int sum = 0;
//		int avg = 0;
//		
//		for(int n:numbers) {
//			sum = sum+n;
//		}
//		avg = sum/3;
//		System.out.println("Sum of all elements :"+ sum);
//		System.out.println("Average of all :"+ avg);
		
		
		
		// Reverse numbers in array
//		
//		int[] arr = {33, 22, 44, 55, 66, 77};
//		
//		for(int i = arr.length-1;i>=0;i--) {
//			System.out.print(arr[i]+" ");
//		}
		
		
		//Revrse using two pointers
		
		int arr[] = {33,22,44,55,66,77};
		int temp = 0;
		
		int left = 0;
		int right = arr.length-1; //5
		
		while(left<right) {
			temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			
			left++;
			right--;
					
		}
		System.out.println(Arrays.toString(arr));
		
		

	}

}
