package com.oops;

public class TestPolyDemo1 {
	
	void hello(Object s) {
		System.out.println("Object");
	}
	
	void hello(String s) {
		System.out.println("String");
	}
	
	void hello(Integer s) {
		System.out.println("Integer");
	}

	void main(String[] args) {
		
		hello("java");
//		hello(null);             //The method hello(Object) is ambiguous for the type TestPolyDemo1
		
	}

}
