package com.oops;

//same method in parent and child called method overriding
class Animal{
	void sound() {
		System.out.println("Parent");
	}
}

class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("Child");
	}
	
}

class BabyDog extends Dog{
	
}

public class TestInhDemo1 {
	
	public static void main(String[] args) {
		
		BabyDog b = new BabyDog();
		b.sound();
	}

}
