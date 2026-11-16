package com.arrays;

public class KthLargestElement {

	public static void main(String[] args) {
		int [] arr = {4,5,7,1,3};
		int k = 3;
		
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

	        System.out.println("Kth Largest Element: " + largest);
	    }
	}


