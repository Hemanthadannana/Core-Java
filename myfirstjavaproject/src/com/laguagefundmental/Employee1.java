package com.laguagefundmental;

public class Employee1 {
	
	String employeName;
	int employeId;
	String designation;
	String department;
	int salary;
	String remoteLocation;
	
	static String companyName = "Suntech Solutions";
	static String companyLocation = "Hi-tech city";

	
	static {
		System.out.println("Welocome to suntech Solutions ! ");
		System.out.println("employee HRMS Portal ");
		System.out.println("----------------------");
	}
	void displayEmployeDetails() {
		System.out.println("Company :"+ companyName);
		System.out.println("Company Loaction :"+ companyLocation);
		System.out.println("                     ");
		System.out.println("Employe Name :"+ employeName);
		System.out.println("Employe Id :"+ employeId);
		System.out.println("Designation :"+ designation);
		System.out.println("Department :"+ department);
		System.out.println("Salary :"+ salary);
		System.out.println("Location :"+ remoteLocation);
		System.out.println("-------------------------");
	}
//	void promptEmploye() {                // without args
//		designation = "Manager";    
//	}
	
	void promptEmploye(String a) {      // with arguments
		designation = a;
	}
	
	void updateSalary() {
		salary+=5000;
	}
	
	void updateLoc() {
		remoteLocation = "KPHB";
	}
	
	void updateLoc(String a) {
		remoteLocation = a;
	}
	 
	

	public static void main(String[] args) {
		Employee1 e = new Employee1();
		e.employeName = "Hemanth";
		e.employeId = 101;
		e.designation = "HR";
		e.department = "IT";
		e.salary = 35000;
		e.remoteLocation = "Srikakulam";
		
		e.displayEmployeDetails();
		e.promptEmploye("Manager");
		e.updateSalary();
		e.updateLoc("kkd");
		e.updateLoc();
//		e.updateLoc("kkd");
		
		e.displayEmployeDetails();
		e.promptEmploye("CEO");
		e.displayEmployeDetails();
		
		
		
		
		

	}

}
