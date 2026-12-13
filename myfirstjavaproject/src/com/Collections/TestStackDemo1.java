package com.Collections;

import java.util.Stack;

public class TestStackDemo1 {

	public static void main(String[] args) {
		Stack<String> s = new Stack<>();    //LIFO -- Last in First out
		
		s.push("Spring");
		s.push("java");
		s.push("Spring boot");
		s.push("My sql");
		
//		s.pop();                     // pop() remove last element
//		System.out.println(s.peek());  //peek() returns what removed from stack. but not removed
		
		
		if(s.empty()) {               //empty() checks 
			s.push("React");
		}
		
		System.out.println(s.search("java"));      //search() from bottom 1
		System.out.println(s);
	}

}
