package com.javaintro;

public class TestDemo2 {
	
	int empid;
	String empname;
	
	void show() {
		System.out.println("Empid:" +empid);
		System.out.println("Empname:"+empname);
	}

	public static void main(String[] args) {
		
		
		TestDemo2 t = new TestDemo2();

		t.empid = 25;
		t.empname = "Hemanth";
		t.show();

	}

}
