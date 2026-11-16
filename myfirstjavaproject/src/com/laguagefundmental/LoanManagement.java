package com.laguagefundmental;

public class LoanManagement {
	
	String  customerName;
	double loanAmount;
	double interestRate;
	double loantenure = 1;
	double siresult;
	double totalAmount;
	double emi;
	
	double calculateInterest(double loanAm,double interest) {
		loanAmount = loanAm;
		interestRate = interest;
		siresult = (loanAmount*loantenure*interestRate)/100;
		return siresult;
		
	}
	double calculateTotalAmount() {
		totalAmount = loanAmount+siresult;
		return totalAmount;
	}
	double calculateMonthlyEmi() {
		emi = totalAmount / (loantenure*12);
		return emi;
	}
	
	void displayLoanSummary() {
		System.out.println("Customer Name :"+customerName);
		System.out.println("Loan Amount :"+loanAmount);
		System.out.println("Interest Rate :"+interestRate);
		System.out.println("Loan tenure :"+loantenure);
		System.out.println("Total amount :"+totalAmount);
		
	}
	
	

	public static void main(String[] args) {
		
		LoanManagement l = new LoanManagement();
		l.customerName = "Hemanth Kumar";
//		l.loanAmount = 100000;
//		l.interestRate = 2;
//		l.loantenure = 1;
		
		double result = l.calculateInterest(100000,2);
		System.out.println(result);
		
		double totalAmountresult = l.calculateTotalAmount();
		System.out.println(totalAmountresult);
		
		double monthlyemiresult = l.calculateMonthlyEmi();
		System.out.println(monthlyemiresult);
		
		l.displayLoanSummary();
		
		
	}

}
