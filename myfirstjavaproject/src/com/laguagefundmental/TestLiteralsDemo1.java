package com.laguagefundmental;

public class TestLiteralsDemo1 {

	public static void main(String[] args) {
		float f1 = 123;
		float f2 = 0123;
//		float f3 = 123.5;
		float f4 = 123.5f;
		float f5 = 0123.5f;
		float f6 = 123f;
		float f7 = 0123f;
		float f8 = 0x11f;
		float f9 = 0x123;
//		float f10 = 0x123.5;             // it doesnot support hexadecimal floating ppints
//		float f11 = 0xabc.5f;
		
		int i = 255;                       // 255       → decimal
		                                                                            
		int i1 = 0b011111111;             //  11111111  → binary
		int i2 = 0377;                    // 0377      → octal 
        
		int i3 = 0XFF;                   // FF        → hexadecimal
		
		System.out.println(f1);
		System.out.println(f2);
//		System.out.println(f3);
		System.out.println(f4);
		System.out.println(f5);
		System.out.println(f6);
		System.out.println(f7);
		System.out.println(f8);
		System.out.println(f9);
		
		System.out.println(i);
		System.out.println(i1);
		System.out.println(i2);
		System.out.println(i3);
		
		
		

	}

}
