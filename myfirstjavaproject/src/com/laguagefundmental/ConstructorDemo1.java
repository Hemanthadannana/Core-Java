package com.laguagefundmental;

public class ConstructorDemo1 {
	
	int id;
	String name;
	
	String city = "Hyd";
	
	
	ConstructorDemo1(){
		id = 101;
		name = "Hemanth";
	}
	
	ConstructorDemo1(int id,String name){
		this.id = id;
		this.name = name;
	}
	
	

	public static void main(String[] args) {
		

		ConstructorDemo1 c1 = new ConstructorDemo1();
		
		System.out.println(c1.id);
		System.out.println(c1.name);
		System.out.println(c1.city);
		
		ConstructorDemo1 c2 = new ConstructorDemo1(100,"vinod");
		System.out.println(c2.id);
		System.out.println(c2.name);
		
		ConstructorDemo1 c3 = new ConstructorDemo1(111,"dhoni");
		System.out.println(c3.id);
		System.out.println(c3.name);


		
		
		

	}

}
