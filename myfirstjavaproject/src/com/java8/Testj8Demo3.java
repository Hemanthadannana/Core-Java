package com.java8;

import java.util.function.Predicate;

public class Testj8Demo3 {

	public static void main(String[] args) {
		
		Predicate<Integer> p1 = (i) -> i%2==0;
		System.out.println(p1.test(10));
	}

}
