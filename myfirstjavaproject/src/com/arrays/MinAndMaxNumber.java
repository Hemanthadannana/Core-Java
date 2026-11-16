package com.arrays;

public class MinAndMaxNumber {

	public static void main(String[] args) {
		int[] arr = {7,11,2,5,10};
		
		int min = arr[0];
		int max = arr[0];
		for(int i = 0;i<arr.length;i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
			else if(arr[i]>max) {
				max = arr[i];
			}
			
		}
		System.out.println("Min value :"+min);
		System.out.println("Max value :"+max);
	}

}
