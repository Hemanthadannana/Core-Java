package com.Constructors;

public class ConstructorDemo2 {
	
	String model;
	String car;
	String colour;
	double price;
	int year;
	
	
	ConstructorDemo2(){
		
	}
	
	ConstructorDemo2(String model){
		this.model = model;
		
	}
	ConstructorDemo2(String model,String car){
		this.model = model;
		this.car = car;
		 	
	}
	
	ConstructorDemo2(String model,String car,String colour){
		this.model = model;
		this.car = car;
		this.colour = colour;
	}
	
	ConstructorDemo2(String model,String car,String colour,double price){
		this.model = model;
		this.car = car;
		this.colour = colour;
		this.price = price;
	}
	
	ConstructorDemo2(String model,String car,String colour,double price,int year){
		this.model = model;
		this.car = car;
		this.colour = colour;
		this.price = price;
		this.year = year;
	}
		 
		
	
	 
	

	public static void main(String[] args) {
		
		ConstructorDemo2  c1 = new ConstructorDemo2();
		c1.display();
		
		ConstructorDemo2  c2 = new ConstructorDemo2("suziki");
		c2.display();
		
		ConstructorDemo2  c3 = new ConstructorDemo2("suziki","ertiga");
		c3.display();
		
		ConstructorDemo2  c4 = new ConstructorDemo2("suziki","ertiga","white");
		c4.display();
		
		ConstructorDemo2  c5 = new ConstructorDemo2("suziki","ertiga","white",1500000.00);
		c5.display();
		
		ConstructorDemo2  c6 = new ConstructorDemo2("suziki","ertiga","white",1500000.00,2026);
		c6.display();
		

	}
	
	void display() {
		System.out.println("Model :"+ model);
		System.out.println("Car :"+ car);
		System.out.println("colour :"+ colour);
		System.out.println("price :"+ price);
		System.out.println("year :"+ year);
		System.out.println("---------------------");
	}

}
