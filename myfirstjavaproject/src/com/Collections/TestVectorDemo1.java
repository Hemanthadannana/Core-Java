package com.Collections;

import java.util.Enumeration;
import java.util.Vector;

public class TestVectorDemo1 {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector<>();       //Fail -Fast 
		
		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		v.addElement(50);
		
		System.out.println(v);
		
		Enumeration<Integer> e = v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
			v.addElement(100);         // Continues loop 
		} 
		
		

	}

}
