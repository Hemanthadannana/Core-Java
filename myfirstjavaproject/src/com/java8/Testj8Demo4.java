package com.java8;

import java.util.function.Function;

public class Testj8Demo4 {

	public static void main(String[] args) {
		         // input output         
		Function<Integer,Integer> f = (i) -> i*i;
		System.out.println(f.apply(10));
		
		Function<String,Integer> f1 = s -> s.length();
		System.out.println(f1.apply("Hemanth"));
		
		
		
		
		
		
		
	}

}
