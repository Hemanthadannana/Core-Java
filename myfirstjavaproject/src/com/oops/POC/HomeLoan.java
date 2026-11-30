package com.oops.POC;
//child
public class HomeLoan extends Loan{

	public static void main(String[] args) {
		HomeLoan h = new HomeLoan();
		
		if(h.getEmployeSal()>500000.00 && h.getCibilScore()>=500 && h.getCibilScore()<=900) {
			System.out.println("Lets check more details");
			
			if(h.isAdharValid() && h.isPanValid() && h.isPhoneValid()) {
				System.out.println("Congratulationn Your home loan got approved !");
				System.out.println("Home loan ROI is:"+h.getROI());
			}else {
				System.out.println("some thing wetn wrong !");
			}
		}else {
			System.err.println("Home Loan got Rejected !!");
		}
	}

}
