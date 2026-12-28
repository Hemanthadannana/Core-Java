package com.java8;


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
