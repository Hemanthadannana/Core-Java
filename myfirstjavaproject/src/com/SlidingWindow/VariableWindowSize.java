package com.SlidingWindow;

public class VariableWindowSize {

	public static void main(String[] args) {
		int[] arr = { 2, 3, 1, 2, 4, 3 };
		int k = 7;

		int left = 0;
		int sum = 0;
		int min = Integer.MAX_VALUE;

		for (int right = 0; right < arr.length; right++) {
			sum = sum + arr[right];

			while (sum >= k) {
				int length = right - left + 1;
				min = Math.min(min, length);
				sum = sum - arr[left];
				left++;
			}
		}
		
		System.out.println(min);
	}

}
