package com.javaintro;

public class TestDemo1 {
	
	void show() {					     //insatnce method
		System.out.println("Welcome to Java world");	
	}
	
	static void hello() {               //static method
		System.out.println("Welcome to Vcube");
	}
	
	
	public static void main(String[] args) {
		System.out.println("Main method started !!");
		
		TestDemo1 t = new TestDemo1();
		
		t.show();
		hello();
		
		


	}

}
