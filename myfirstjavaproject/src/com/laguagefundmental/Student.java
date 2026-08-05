package com.laguagefundmental;

public class Student {
	
	static String collegename =  "kiet";
	
	String studentName;
	int telugumarks;
	int englishmarks;
	int hindimarks;
	int totalmarks;
	float percentage;
	
	void calculateTotal() {
		totalmarks = telugumarks+englishmarks+hindimarks;

		calculatepercent();
	}
	
	void calculatepercent() {
		percentage = totalmarks/3;
		display();
		
	}
	
	void display() {
		System.out.println("College Name :"+collegename);
		System.out.println("StudentName :"+studentName);
		System.out.println("Telugumarks :"+telugumarks);
		System.out.println("Englishmarks :"+englishmarks);
		System.out.println("Hindimarks :"+hindimarks);
		System.out.println("Totalmarks :"+totalmarks);
		System.out.println("Percentage :"+percentage);
		System.out.println("-------------------------------");
	}

	public static void main(String[] args) {
		
		Student s = new Student();
		s.studentName = "Hemanth";
		s.telugumarks = 99;
		s.englishmarks = 90;
		s.hindimarks = 95;
		s.calculateTotal();
		
		Student s1 = new Student();
		s1.studentName = "Vinod";
		s1.telugumarks = 99;
		s1.englishmarks = 90;
		s1.hindimarks = 98;
		s1.calculateTotal();
		

	}

}










