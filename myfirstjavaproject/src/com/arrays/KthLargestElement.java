package com.arrays;

import java.util.Scanner;

public class KthLargestElement {

	public static void main(String[] args) {
		int [] arr = {4,5,7,7,1,3};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter k value:");
		int k = sc.nextInt();
		
		if(k<1 || k>arr.length) {
			System.out.println("Invalid k value");
			return;
		}
		 int largest = Integer.MAX_VALUE;

	        for (int i = 0; i < k; i++) {

	            int max = Integer.MIN_VALUE;

	            for (int j = 0; j < arr.length; j++) {

	                if (arr[j] > max && arr[j] < largest) {
	                    max = arr[j];
	                }
	            }

	            largest = max;
	        }

	        System.out.println(k +" Largest Element: " + largest);
	    }
	}


