package com.Collections;

//import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

// Duplicates are not allowed.
// insertion order preserved with capacity 16 -->
//     means each value divided by 16 based on reminder it will print.

// HashSet is working based on HashMap

// if size is reached to 16*0.75load factor = 12 values  its called threshold and after its increasing to 32

public class TestSetDemo1 {

	public static void main(String[] args) {
//		Set<Integer> s = new HashSet<>();  //load factor we can also give like (20,0.5F)
		Set<Integer> s = new LinkedHashSet<>(); 
		
		// Linked HashSet follow insertion Order where HashSet follow by Hash Code
		s.add(10);
		s.add(10);
		s.add(10);
		s.add(10);   // 10%16            
		s.add(20);  //4
		s.add(16);  //0
		s.add(100);  //4
		s.add(1);    //1
		
		// if values are more than 12 then calculated by 32 not 16
		
//		s.add(32);
//		s.add(75);
//		s.add(801);
//		s.add(900);
//		s.add(95);
//		s.add(101);
//		s.add(11);
//		s.add(12);
		
		
		System.out.println(s);  //16 1 20 100 10
		
	}

}
