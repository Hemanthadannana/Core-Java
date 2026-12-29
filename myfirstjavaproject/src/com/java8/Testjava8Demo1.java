package com.java8;

// without lambda expressions


interface In1{
	void hello();
}

public class Testjava8Demo1 {

	public static void main(String[] args) {
		
		In1 i = new In1() {
			public void hello() {
				System.out.println("hello world");
			}
		};
		
		i.hello();
		
		
	}

}
