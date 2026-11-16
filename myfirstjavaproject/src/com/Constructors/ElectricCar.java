
package com.Constructors;

class Vechile {
	
	String type;
	
	
	Vechile(String type){
		this.type = type;
		
	}
	
}

class Car extends Vechile{
	String brand;
	double price;
	
	
	
	Car(String type,String brand,double price){
		super(type);
		this.brand = brand;
		this.price = price;
		
	}
}


public class ElectricCar extends Car{
	int batteryCapacity;
	
	ElectricCar(String type,String brand,double price,int batteryCapacity){
		
		super(type,brand,price);
		this.batteryCapacity= batteryCapacity;
		
	}
	
	public static void main(String[]args) {
		ElectricCar e = new ElectricCar("car","xuv 700",150000.00,2500);
		e.display();
		
		
	}
	
	void display() {
		System.out.println("Type :"+type);
		System.out.println("Brand :"+brand);
		System.out.println("Price :"+price);
		System.out.println("batteery :"+batteryCapacity);
	}
}









