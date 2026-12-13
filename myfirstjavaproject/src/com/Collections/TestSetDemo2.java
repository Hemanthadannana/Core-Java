package com.Collections;

import java.util.HashSet;
import java.util.Set;

public class TestSetDemo2 {

	public static void main(String[] args) {
		Set<String> s = new HashSet<>();
		s.add("Hemanth");
		System.out.println("Hemanth".hashCode() %16);
		s.add("Vinod");
		System.out.println("Vinod".hashCode() %16);
		s.add("Raki");
		System.out.println("Raki".hashCode() %16);
		s.add("Navadeep");
		System.out.println("Navadeep".hashCode() %16);
		
		System.out.println(s);
	}

}
