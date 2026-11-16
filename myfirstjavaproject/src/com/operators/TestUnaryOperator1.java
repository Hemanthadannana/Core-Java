package com.operators;

import java.util.Scanner;

public class TestUnaryOperator1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your marks :");
		int marks = sc.nextInt();
		
//		100 to 91 -> S Grade
//		90 to 81 -> A Grade
//		80 to 71 -> B Grade 
//		51 to 70 -> C Grade
//		41 to 50 -> D Grade
//		35 to 40 -> E Grade
//		0 to 34 -> Failed

		
		String result = (marks>90)? "S grade"
						:(marks>80)? "A grade"
						:(marks>70)? "B grade"
						:(marks>50)? "C grade"
						:(marks>40)? "D grade"
						:(marks>=35)? "pass"
						: "Failed";
		System.out.println(result);
	}

}
