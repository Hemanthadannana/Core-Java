package com.GUT;

import java.util.Scanner;

public class LargesrWord {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Sentence :");
		String str = sc.nextLine();
		

		String[] word = str.split(" ");

		String longest = "";

		for (String w : word) {
			w = w.replaceAll("[^a-zA-Z0-9]", "");

			if (w.length() > longest.length()) {
				longest = w;
			}
		}

		System.out.println(longest);
		sc.close();
	}

}
