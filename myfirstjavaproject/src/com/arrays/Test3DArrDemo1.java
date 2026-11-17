package com.arrays;

import java.util.Arrays;

//here 3 positions means 3 matrix --> 0[3x3] 1[3x3] 2[3x3]
public class Test3DArrDemo1 {

	public static void main(String[] args) {
		int[][][] arr = new int[3][3][3];
		
		arr[0][0][0] = 10;
		arr[1][1][1] = 20;
		arr[2][2][2] = 30;
		
		for(int[][] a2:arr) {
			for(int[] a1:a2) {
				for(int a:a1) {
					System.out.print(a+" ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
