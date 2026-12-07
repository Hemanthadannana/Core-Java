package com.GUT;

import java.util.Scanner;

public class StringFrequencyCount {

	public static void main(String[] args) {

		String str = "banana";

		for (int i = 0; i < str.length(); i++) {

			int count = 0;
			boolean visited = false;

			// 1st loop: Check previous characters
			for (int j = 0; j < i; j++) {

				if (str.charAt(i) == str.charAt(j)) {
					visited = true;
					break;
				}
			}

			if (visited) {             //skip 2nd loop when visited true
				continue;
			}

			// 2nd loop: Count frequency
			for (int j = 0; j < str.length(); j++) {

				if (str.charAt(i) == str.charAt(j)) {
//					count++;
				}
			}

//			System.out.println(str.charAt(i) + " = " + count);
			System.out.println(str.charAt(i));
		}
	}

}
