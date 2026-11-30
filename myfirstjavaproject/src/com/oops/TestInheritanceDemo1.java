package com.oops;

//parent reference child object --> parent class only executed 
//if parent and child same method override method child will execute
// This is called up-casting -Dynamic method dispatching

//1. Parent reference + Parent object  --> parent access only
//2. Child reference + Child object    --> both
//3. Parent reference + Child object ⭐Idi upcasting: --> parent only but overriden method if
class A{
	void show() {
		System.out.println("Parent");
	}
}

class B extends A{
	void show() {
		System.out.println("child");
	}
}

public class TestInheritanceDemo1 {


	public static void main(String[] args) {
		
		A a = new B();
		a.show();
		
		
	}

}
