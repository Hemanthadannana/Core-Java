package com.GUT;

import java.util.Scanner;

public class RemoveDuplicatesString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String s = sc.nextLine();
		
		for(int i = 0;i<s.length();i++) {
			
			boolean visited = false;
			
			for(int j = 0;j<i;j++) {
				if(s.charAt(i)==s.charAt(j)) {
					visited = true;
					break;
				}
			}
			
			if(visited) {
				continue;
			}
			
			for(int j = 0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					
				}
			}
			System.out.print(s.charAt(i) + "");
		}
		sc.close();
	}

}
