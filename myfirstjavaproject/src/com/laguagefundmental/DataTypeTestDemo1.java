package com.laguagefundmental;

public class DataTypeTestDemo1 {
//Primitive Data Types
	
	//byte range --> 1 byte --> 8 bits--> 2^8-1 --> -128,-127_ _ _ 0,1_ _ 126,127
	
	byte b = 127;   
	byte b1 = (byte)132;
	byte b2 = 'Z';
	
	short s = 'H';           //short range 2 bytes --> 16 bits 
	
	int i = 'E';                 // int range 4 bytes --> 32 bits
	
	long l = 'M';            // long range 8 bytes --> 64 bits
	
	float f = 'A';         // float range 4 bytes --> 32 bits
	
	double d = 'B';         // double range 8 bytes --> 64 bits
	
	char c = 'A';
	char c1 = 97;
	
	boolean boo = true;       // 1 bit
	

	public static void main(String[] args) {
		DataTypeTestDemo1 d = new DataTypeTestDemo1();
		
		System.out.println("Byte value :"+d.b);
		System.out.println("Byte value :"+d.b1);
		System.out.println("Byte value :"+d.b2);
		System.out.println("Short value :"+d.s);
		System.out.println("Int value :"+d.i);
		System.out.println("Long value :"+d.l);
		System.out.println("Float value :"+d.f);
		System.out.println("Double value :"+d.d);
		System.out.println("Char value :"+d.c);
		System.out.println("Char value :"+d.c1);
		System.out.println("Boolean value :"+d.boo);
		
		

	}

}
