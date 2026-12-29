package com.java8;

import java.util.function.Consumer;

public class Testj8Demo5 {

	public static void main(String[] args) {
		
		Consumer<String> c = s -> System.out.println(s);
		c.accept("Hemanth");
		
	}

}
