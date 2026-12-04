package com.GUT;

public class QuickSort {

	static void quickSort(int[] arr, int low, int high) {
		if (low < high) {
			int pivoteIndex = partition(arr, low, high);

			// recursion repeat
			quickSort(arr, low, pivoteIndex - 1); // left
			quickSort(arr, pivoteIndex + 1, high); // right

		}

	}

	static int partition(int[] arr, int low, int high) {
		int pivote = arr[low]; /// first element as pivote
		int start = low;
		int end = high;

		while (start < end) {
			while (start <= high && arr[start] <= pivote) {
				start++;
			}

			while (arr[end] > pivote) {
				end--;
			}

			if (start < end) {
				swap(arr, start, end);
			}
		}
		swap(arr, low, end);  //pivote place in correct position
		return end;
	}

	static void swap(int[] arr, int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
	}

	public static void main(String[] args) {
		int[] arr = { 12, 4, 21, 30, 25, 17, 5, 8 };

		quickSort(arr, 0, arr.length - 1);
		
		for(int n:arr) {
			System.out.print(n + " ");
		}

	}

}
