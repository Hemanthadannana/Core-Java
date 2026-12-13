package com.arrays;

public class MissingNumbers {

	public static void main(String[] args) {
		int[] arr = {1,2,4,6,10};
		
		int max = 0;
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
				
		}
		for(int i = 1;i<=max;i++) {
			
			boolean found = false;
			for(int j = 0;j<arr.length;j++) {
				if(i==arr[j]) {
					found = true;
					break;
				}
			}
			if(!found) {
				System.out.print(i + " ");
			}
		}
	}

}
