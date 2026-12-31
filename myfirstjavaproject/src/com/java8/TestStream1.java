package com.java8;

import java.util.Arrays;
import java.util.List;


public class TestStream1 {

	public static void main(String[] args) {
		
		List<Integer> l = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		l.stream()
			.filter(n-> n%2==0)
			.forEach(n -> System.out.println(n));
					//or
//			.forEach(System.out::println);
			
		
	}

}
