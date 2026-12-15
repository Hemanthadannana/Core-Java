package com.GUT;

public class DuplicatesPrint {

	public static void main(String[] args) {
		System.out.println("main method started");
		String str = "programming";
		
		for(int i = 0;i<str.length();i++) {
			boolean found = false;
			
			for(int j = 0;j<i;j++) {
				if(str.charAt(i)==str.charAt(j)) {
					found = true;
					break;
				}
			}
			if(!found) {
				continue;
			}
			
			for(int j = 0;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					
				}
			}
			System.out.print(str.charAt(i)+ "");
		}
	}

}
