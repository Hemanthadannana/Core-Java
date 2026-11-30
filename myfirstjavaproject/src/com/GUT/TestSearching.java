package com.GUT;

import java.util.Scanner;

public class TestSearching {
	

	public static void main(String[] args) {
		System.out.println("main method started");
		
		int[] arr = { 10, 20, 30, 40, 50, 60};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter target value: ");
		int target = sc.nextInt();
		

		int start = 0;
		int end = arr.length - 1; // 5
		

		while (start <= end) {
			int mid = (start + end) / 2; //2
			
			if (target == arr[mid]) {
				System.out.println(mid);
				return;
			} else if (target > arr[mid]) {
				start = mid+1;
			} else if (target < arr[mid]) {
				end = mid-1;
			}
		}
		System.out.println(-1);
		
		
		
		
//		if(index>=0) {
//			System.out.println("element found at :"+index);
//		}
//		else {
//			System.out.println("element not found :"+index);
//		}
		
	}

}
