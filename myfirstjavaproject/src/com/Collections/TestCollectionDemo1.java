package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
		Collection<Object> c = new ArrayList<>();
		
		c.add(7);
		c.add("Hemanth");
		c.add(21.2);
		
		System.out.println(c);
		
		for(Object c1:c) {
			System.out.println(c1);
		}
		
	}

}
