package com.Constructors;



//Note : this()  → same class constructor
//       super() → parent class constructor

public class Chiru {
	
	int age;
	int mcount;
//	
	Chiru(){
		System.out.println("hiiiiii");
		
	}
	
	Chiru(int age,int mcount){
		this.age = age;
		this.mcount = mcount;
	}
	
	public static void main(String[]args) {
		System.out.println("chiru called");
	}

}


//implicit super constructor Chiru() is undefined for default constructor. Must define an explicit constructor

class Ram extends Chiru{
	
	Ram(){
		super(38,16);
		
	}
	
	public static void main(String[]args) {
		System.out.println("Ram called");
		
		Ram r = new Ram();
		r.display();
		
		
		
	}
	
	void display() {
		System.out.println("Age :"+age);
		System.out.println("Movie count :"+mcount);
	}
}
