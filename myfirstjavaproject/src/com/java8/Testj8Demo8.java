package com.java8;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class Testj8Demo8 {

	public static void main(String[] args) {
		BiPredicate<Integer,Integer> bp = (a,b) -> a+b>=20;
		System.out.println(bp.test(5,7));
		
		BiFunction<Integer,Integer,Integer> bf = (c,d) -> c*d;
		System.out.println(bf.apply(10, 20));
		
		
		//void method cannot return 
		BiConsumer<Integer,Integer> bc = (e,f) -> System.out.println(e+f);
		bc.accept(1,10);
		
	}

}
