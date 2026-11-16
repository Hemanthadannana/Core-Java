package com.laguagefundmental;

public class MethodsDemo2 {
	int result;

	
	void addition(int a,int b) {
		result = a+b;
		System.out.println("sum :"+result);
		subtraction(26);
	}
	void  subtraction(int b) {
		result = result-b;
		System.out.println("Diff :"+result);
		multiplication(3);
	}
	void multiplication(int b) {
		result = result*b;
		System.out.println("Multi :"+result);
		division(2);
	}
	void division(int b) {
		result = result/2;
		System.out.println("Div :"+result);
	}

	public static void main(String[] args) {
		MethodsDemo2 m = new MethodsDemo2();
		m.addition(10,20);		
//		m.subtraction(26);
//		m.multiplication(3);
//		m.division(2);
		
		

	}

}
