package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

// Right to left
// arr = 1 2 3 4 5
// rotate = 2
//step 1--> 5 1 2 3 4
//step 2--> 4 5 1 2 3

public class TestRotateRightToLeft {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5}; // 
		
		System.out.println("before Rotate:");
		System.out.println(Arrays.toString(arr));
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many times you want to rotate:");
		int r = sc.nextInt();
		
		RotateArrRightToLeft(arr,r);
		
		System.out.println("After Rotate :");
		System.out.println(Arrays.toString(arr));
	}
	
	static void RotateArrRightToLeft(int[] arr, int r){
		
		int start = 0;
		int end = arr.length-1;  //4
		
		ReverseArr(arr,start,end);   //1️ Reverse entire array    --> 5 4 3 2 1
		
//		ReverseArr(arr,start,r-1);   // 2️ Reverse first r elements  -- r=2 --> 4 5| 3 2 1 
		
//		ReverseArr(arr,r,end);      // 3️ Reverse remaining elements --> 4 5 1 2 3
		
	}
	
	static void ReverseArr(int[] arr,int start,int end){
		int temp = 0;
		
		      // 0<4 --> 5 1 2 3 4
		      // 1<3 --> 4 5 1 2 3
		      // 2<2 --> false
		while(start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
		
		
	}
	

}
