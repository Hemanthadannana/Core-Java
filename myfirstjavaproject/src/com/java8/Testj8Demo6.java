package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Testj8Demo6 {

	public static void main(String[] args) {
		
//		List<Integer> l = new ArrayList<>();
//		l.add(10);
//		l.add(20);
//		l.add(30);
//		l.add(40);
//		l.add(50);
//		System.out.println(l);
		
		List<Integer> l = Arrays.asList(10,20,35,40,50);
		System.out.println(l);
		
		Predicate<Integer> p = (i) -> i%2==0;
		for(int n:l) {
			if(p.test(n)) {
				System.out.println(n);
			}
		}
	}

}
