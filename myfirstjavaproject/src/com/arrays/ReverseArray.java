package com.arrays;

public class ReverseArray {

	public static void main(String[] args) {
		int [] arr = {10,20,30,40,50};
		
		int start = 0;
		int end = arr.length-1;
		int temp = 0;
		while(start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--;
		}
		
		for(int i = 0; i<=arr.length-1;i++) {
			System.out.print(arr[i]+ " ");
		}
////		for(int n:arr) {
////			System.out.print(n + " ");
////		}
//		System.out.println();
		
		//2nd way
		
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
		
	}

}
