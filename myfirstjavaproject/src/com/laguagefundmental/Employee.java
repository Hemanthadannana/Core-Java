package com.laguagefundmental;

public class Employee {
	
	String employeName = "Hemanth Kumar";
	double monthlySal = 5000;
	double monthlyGst = 3;
	double monthlyPf = 2;
	double netMonthlySal;
	
	double annualGst;
	double annualPf;
	double annualNetSal;
	
	void calculateMonthlyPF() {
		
		monthlyPf = (monthlySal*(monthlyPf/100));
	}
	
	void calculateMonthlyGSt() {
		monthlyGst = (monthlySal*(monthlyGst/100));
	}
	
	void calculateMonthlySal() {
		netMonthlySal = (monthlySal-monthlyPf-monthlyGst);
	}
	
	void calculateAnnualGst() {
		annualGst = monthlyGst*12;
	}
	
	void calculateAnnulaPf() {
		annualPf = monthlyPf*12;
		
	}
	
	void calculateAnnualNetSal() {
		annualNetSal = netMonthlySal*12;
	}
	
	void displayEmployedetails() {
		System.out.println("Eeployee Name :"+ employeName);
		System.out.println("Empolyee Salary :"+monthlySal);
		System.out.println("GST Deduction :"+ monthlyGst);
		System.out.println("PF Deduction :"+ monthlyPf);
		System.out.println("----------------------------");
		System.out.println("Net Montly Sal :"+ netMonthlySal);
		System.out.println("Annual GST Deduction :"+ annualGst);
		System.out.println("Annual PF Deduction :"+ annualPf);
		System.out.println("Annual Salary :"+ annualNetSal);
		
		
	}
	

	public static void main(String[] args) {
		Employee e = new Employee();
		
		e.calculateMonthlyPF();
		e.calculateMonthlyGSt();
		e.calculateMonthlySal();
		
		e.calculateAnnualGst();
		e.calculateAnnulaPf();
		e.calculateAnnualNetSal();
		e.displayEmployedetails();
		
	

	}

}
