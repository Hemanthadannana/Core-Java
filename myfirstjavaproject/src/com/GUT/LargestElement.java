package com.GUT;

public class LargestElement {

	public static void main(String[] args) {
		int[] arr = { 3, 76, 54, 90, 7 };

//		int largest = arr[0];
//
//		for (int i = 1; i < arr.length; i++) {
//			if (arr[i] > largest) {
//				largest = arr[i];
//			}
//		}
//		System.out.println(largest);

		// 2nd largest

//		int large = Integer.MIN_VALUE;
//		int secondlarge = Integer.MIN_VALUE;
//
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] > large) {
//				secondlarge = large;
//				large = arr[i];
//			} else if (arr[i] > secondlarge && arr[i] != large) {
//				secondlarge = arr[i];
//			}
//		}
//		System.out.println(secondlarge);

		// 3rd largest

		int large = Integer.MIN_VALUE;
		int secondlarge = Integer.MIN_VALUE;
		int thirdlarge = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > large) {
				thirdlarge = secondlarge;
				secondlarge = large;
				large = arr[i];
			} else if (arr[i] > secondlarge && arr[i] != large) {
				thirdlarge = secondlarge;
				secondlarge = arr[i];
			} else if (arr[i] > thirdlarge && arr[i] != large && arr[i] != secondlarge) {
				thirdlarge = arr[i];
			}
		}

		System.out.println("1st Large " + large);
		System.out.println("2nd Large " + secondlarge);
		System.out.println("3rd Large " + thirdlarge);

	}

}
