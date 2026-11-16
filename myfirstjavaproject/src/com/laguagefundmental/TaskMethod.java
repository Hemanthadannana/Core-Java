package com.laguagefundmental;

public class TaskMethod {
	
	static int Addition(int a,int b) {
		int x = Subtraction(a,b);
		return x;
	}
	static int Subtraction(int a,int b) {
		return a-b;
	}
	int Multiply(int a,int b) {
		Division(a,b);
		return a*b;
	}
	float Division(int a,float b) {
		return a/b;
	}

	public static void main(String[] args) {
		
		TaskMethod t2 = new TaskMethod();
		int result = Addition(10,5);
		System.out.println(result);
		
		int resultt = t2.Multiply(7, 7);
		System.out.println(resultt);
		

	}

}
