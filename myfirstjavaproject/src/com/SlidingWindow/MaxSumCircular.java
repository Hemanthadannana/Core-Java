package com.SlidingWindow;

import java.util.Scanner;

public class MaxSumCircular {

	public static void main(String[] args) {
		
		int[] arr = {-2,4,3,7,1,2};
		
		int sum = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter k value :");
		int k = sc.nextInt();
		
		for(int i = 0;i<k;i++) {
			sum = sum+arr[i];
		}
		
		int max = sum;
		
		for(int i =k;i<arr.length;i++) {
			sum = sum - arr[i-k];
			sum = sum+arr[i];
			
			if(sum>max) {
				max = sum;
			}
		}
		System.out.println(max);
		
	}

}
