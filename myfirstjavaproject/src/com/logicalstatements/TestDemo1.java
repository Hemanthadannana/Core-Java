package com.logicalstatements;

/// Print 1 to 100 numbers without using loops
/// Using Recursion
/// Recursion means : Method itself ni call cheyyadam


public class TestDemo1 {
	
	static void printNumbers(int n){
		if(n>100) {
			return;
		}
		System.out.print(n + " ");
		printNumbers(n+1); // method call itself
		
	}
    

	public static void main(String[] args) {
		printNumbers(1);
		

	}

}
