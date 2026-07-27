package com.javaintro;

public class TestDemo3 {
	
	static TestDemo3 t = new TestDemo3();  //create object in class we can access multiple objects
	
	
	static void method1() {
		t.method2();
		System.out.println("method1 called ");
	}
	
	void method2() {
		method3();
		System.out.println("method2 called ");
	}
	
	static void method3() {
	
		t.method4();
		System.out.println("method3 called ");
	}
	void method4() {
		System.out.println("method4 called ");
	}
	

	public static void main(String[] args) {
		System.out.println("main method started! ");
		method1();
		
		System.out.println("method ended! ");

	}

}
