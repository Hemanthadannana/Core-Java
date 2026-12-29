package com.java8;

//with  lambda

//Lambda Expression is a concise way of writing an implementation of a Functional Interface 
//without creating a separate class or method implementation explicitly.

interface In2{
	void hello();
}
public class Testjava8Demo2 {

	public static void main(String[] args) {
		
		In2 i = ()->{
			System.out.println("Hello java");
		};
		
		i.hello();

	}

}
