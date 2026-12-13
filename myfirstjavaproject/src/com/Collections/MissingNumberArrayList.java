package com.Collections;

import java.util.ArrayList;

public class MissingNumberArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>();
		
		arr.add(1);
		arr.add(3);
		arr.add(5);	
		arr.add(7);
		arr.add(10);
		
		int max = 0;
		
		for(int i = 0;i<arr.size();i++) {
			if(arr.get(i)>max) {
				max = arr.get(i);
			}
		}
		
		for(int i = 1;i<=max;i++) {
			if(!arr.contains(i)) {
				System.out.print(i + " ");
			}
		}
	}

}
