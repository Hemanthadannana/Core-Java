package com.Constructors;

public class Bike {
	
	String bike;
	String colour;
	double price;
	
	
	Bike(){
		this("FZ");
	}
	
	Bike(String bike){
		this(bike,"white");
		
	}
	
	Bike(String bike,String colour){
		this(bike,colour,100000.00);
		
	}
	Bike(String bike,String colour,double price){
		this.bike = bike;
		this.colour = colour;
		this.price = price;
		
	}

	public static void main(String[] args) {
		
		Bike b1 = new Bike();
		b1.display();
		
		Bike b2 = new Bike("RE");
		b2.display();
		
		Bike b3 = new Bike("pulsar","black",10000.00);
		b3.display();

	}
	
	void display() {
		System.out.println("Bike :"+bike);
		System.out.println("Colour :"+colour);
		System.out.println("Price :"+price);
		System.out.println("--------------------");
	}

}
