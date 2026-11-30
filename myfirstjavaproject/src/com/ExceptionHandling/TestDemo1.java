package com.ExceptionHandling;

public class TestDemo1 {

	public static void main(String[] args) {
		try {
			String s = "hemanth";
			String s2 = null;
			System.out.println(s.length());
			System.out.println(s2.length());
		}catch(Exception e) { //NullPointerException
			e.printStackTrace();
		}
		
		try {
			int[] arr = new int[4];
			System.out.println(arr[4]);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		try {
			Object obj = "java";
			Integer num = (Integer)obj;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
