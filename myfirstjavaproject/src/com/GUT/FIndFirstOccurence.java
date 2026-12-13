package com.GUT;

import java.util.Scanner;

//1. Given a string, find the first character that appears only once.
//Example:
//Input:
//str = "VcubeJava"
//Output:
//V

public class FIndFirstOccurence {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String s = sc.nextLine();

		for (int i = 0; i < s.length(); i++) {
			int count = 0;

			for (int j = 0; j < s.length(); j++) {
				if (s.charAt(i) == s.charAt(j)) {
					count++;
				}
			}
			if (count == 1) { // count>1: pedite first repeating character
				System.out.println(s.charAt(i));
				break;
			}

		}
		
		sc.close();
	}

}
