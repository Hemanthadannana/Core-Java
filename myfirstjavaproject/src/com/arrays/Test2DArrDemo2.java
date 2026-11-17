package com.arrays;

public class Test2DArrDemo2 {

	public static void main(String[] args) {
		String[][] arr = new String[2][2];
		
		arr[0][0] = "Hemanth";
		arr[0][1] = "Vinod";
		
		arr[1][0] = "Raki";
		arr[1][1] = "Dori";
		
		System.out.println(arr);
		for(String[] str:arr) {
			for(String s:str) {
				System.out.print(s + " ");
				
			}
			System.out.println();
			
		}
	}

}
