package com.javaintro;

public class TestDemo4 {
	
	
	void hello() {
		System.out.println("good morning ");
		show();
	}
	void show() {
		System.out.println("Welcome to vcube ");
		div();
	}
	void div() {
		System.out.println("Welcome to java ");
		name();
	}
	void name() {
		System.out.println("vanakkam ");
	}
	
	static {
		TestDemo4 t = new TestDemo4();
		t.hello();
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		
		
	
	}

}
