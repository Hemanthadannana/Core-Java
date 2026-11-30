package com.oops;

public class Parent {

	void show() {
		System.out.println("parent");
	}

}

class Child extends Parent {
	void show() {
		System.out.println("Child");
	}

	public static void main(String[] args) {
		Parent p = new Child();
		p.show();
		
	}
}



