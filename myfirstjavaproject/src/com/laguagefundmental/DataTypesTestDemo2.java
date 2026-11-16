package com.laguagefundmental;

public class DataTypesTestDemo2 {
	
	Integer studentId;
	String studentName;
	String gender;
	String branchName;
	String collegeName;
	
	DataTypesTestDemo2(){
		
	}
	
	void display() {
		System.out.println("Student Id :"+studentId);
		System.out.println("Student Name :"+studentName);
		System.out.println("Gender :"+gender);
		System.out.println("Branch Name :"+branchName);
		System.out.println("College Name :"+collegeName);
		System.out.println("-----------------------------");
	}
	

	public static void main(String[] args) {
		DataTypesTestDemo2 d = new DataTypesTestDemo2();
		d.studentId = 7;
		d.studentName = "Hemanth Kumar";
		d.gender = "Male";
		d.branchName = "CSM";
		d.collegeName = "KIET";
		
		d.display();
		
		DataTypesTestDemo2 d1 = new DataTypesTestDemo2();
		d1.studentId = 1;
		d1.studentName = "Vinod Kumar";
		d1.gender = "Male";
		d1.branchName = "CSM";
		d1.collegeName = "KIET";
		
		d1.display();
		
		
		

	}

}
