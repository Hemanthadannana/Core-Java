package com.logicalstatements;

/// print even alphabets 
/// 2 : B
/// 4 : D...

public class ForLoop2 {

	public static void main(String[] args) {
		
		for(char c = 'A';c <= 'Z'; c++) {
			
			int position = c-'A'+1;
			if(position%2==0) {
				System.out.println(position + ":" + c);
				
			}
			
			
		}
	}

}
