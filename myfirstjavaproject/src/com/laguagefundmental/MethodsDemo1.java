package com.laguagefundmental;

public class MethodsDemo1 {
	
//No return type No parameters
	
	static void display() {
		System.out.println("Welcome to java !");
	}
// NO return type with parameters
	
	static void addition(int a,int b) {
		int sum = a+b;
		System.out.println(sum);
		
	}
	static void subtraction(int a,int b) {
		int dif = a-b;
		System.out.println(dif);
	}
	static void multiplication(int a,int b) {
		System.out.println(a*b);
	}
	static void division(float a,int b) {
		System.out.println(a/b);
	}
	static void modulus(double a,float b) {
		System.out.println(a%b);
	}
	
//with return type No parameter
	
	static int add() {
		int a = 41;
		int b= 24;
		return a+b;
	}
	
	
//with return type + with parameters
	 static int add(int a,int b) {
		 return a+b;
	 }
	 static int rectangle(int l,int b) {
		 return l*b;
	 }
	 
	 //----------------------------------------------
	 
	 static void square(int a) {
		 System.out.println(a*a);
	 }
	 static void cube(int a) {
		 System.out.println(a*a*a);
	 }
	 static void max(int a,int b) {
		 System.out.println(Math.max(a, b));
	 }
	 static void min(int a,int b) {
		 System.out.println(Math.min(a, b));
	 }
	 static void checkEven(int a) {
		 if(a%2==0) {
			 System.out.println("Even"); 
		 }
		 else {
			 System.out.println("odd");
		 }
	 }
	 static void squareRoot(float a) {
		 System.out.println(Math.sqrt(a));
	 }
	 static void simpleInterest(int P,int T,int R) {
		 System.out.println((P*T*R)/100);
	 }
	 static void average(int a,int b,int c) {
		 System.out.println((a+b+c)/3);
	 }
	 static void checkNumber(int a) {
		 if(a>=0) {
			 System.out.println("positive");
		 }
		 else {
			 System.out.println("negative");
		 }
	 }
	 static void calculateResult(int a ,int b,int c,int d,int e) {
		 int total = a+b+c+d+e;
		 double percentage = (total/500.0)*100;
		 System.out.println(total);
		 System.out.println(percentage);
	 }
	 static void areaofCircle(int r) {
		 System.out.println(3.14*r*r);
	 }

	public static void main(String[] args) {
		display();
		System.out.println("------------");
		
		addition(10,10);
		subtraction(10,3);
		multiplication(5,5);
		division(10,3);
		modulus(50,4);
		System.out.println("--------------");
		
		int addresult = add();
		System.out.println(addresult);
		System.out.println("--------------");
		
		int result = add(49,20);
		System.err.println(result);
		int res = rectangle(4,3);
		System.out.println(res);
		System.out.println("---------------");
		
		System.out.println("Method Ideas !!");
		square(7);
		cube(4);
		max(34,77);
		min(34,77);
		checkEven(7);
		squareRoot(256);
		simpleInterest(100000,5,2);
		average(34,25,43);
		checkNumber(-10);
		calculateResult(95,80,85,92,70);
		areaofCircle(5);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
