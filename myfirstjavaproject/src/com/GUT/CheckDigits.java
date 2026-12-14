package com.GUT;

import java.util.Scanner;

public class CheckDigits {

	public static void main(String[] args) {
		Scanner sc  = new  Scanner(System.in);
		System.out.println("Enter a String :");
		String s = sc.next();
		
		boolean flag = false;
		
		for(int i = 0;i<s.length();i++) {
			
			if(s.charAt(i)<0 || s.charAt(i)<9) {
				flag = true;
				break;
			}
			
		}
		System.out.println(flag);
		sc.close();
	}

}
