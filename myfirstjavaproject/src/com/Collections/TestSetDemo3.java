package com.Collections;

import java.util.HashSet;
import java.util.Set;

// Remove duplicates 
public class TestSetDemo3 {

	public static void main(String[] args) {
		
		
		int[] arr = {10,20,30,10,30,50,70};
		
		Set<Integer> s = new HashSet<>();
		
		for(Integer n :arr) {
			if(s.add(n)) {
				System.out.print(n + " ");
			}
		}
	
		
//		System.out.println(s);
	}

}
