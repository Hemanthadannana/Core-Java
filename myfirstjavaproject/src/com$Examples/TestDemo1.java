package com$Examples;

public class TestDemo1 {

	public static void main(String[] args) {
		try {
			String s = "abc";
			int a = Integer.valueOf(s);
			
			System.out.println(a);
		} catch (Exception e) {
			e.printStackTrace(); //java.lang.NumberFormatException
		}
	}

}
