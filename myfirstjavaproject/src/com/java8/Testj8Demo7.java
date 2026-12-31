package com.java8;

import java.util.function.BiConsumer;

public class Testj8Demo7 {

	public static void main(String[] args) {
		
		BiConsumer <Integer,Integer> c= (a,b)-> System.out.println(a*b);
		c.accept(7, 7);
	}

}
