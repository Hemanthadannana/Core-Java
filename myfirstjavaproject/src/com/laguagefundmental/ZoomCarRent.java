package com.laguagefundmental;
import java.util.Scanner;

public class ZoomCarRent {
	

	
	String CompanyName(){
		return "ZoomCar";
	}
	
	double DailyRent(int days) {
		return 1500*days;
	}
	
	double Insurence() {
		return 500;
	}
	
	double Total(double DailyRent,double Insurence) {
		return DailyRent + Insurence;
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ZoomCarRent z = new ZoomCarRent();
		
//		System.out.println("Enter name");
//		String cname = sc.nextLine();
//		
//		String name = z.CompanyName(cname);
//		System.out.println(name);
		
		String name = z.CompanyName();
		System.out.println("company Name :"+name);
		System.out.println("------------------------");
		
		System.out.println("Enter days");
		int days = sc.nextInt();
		
		double dailyRent = z.DailyRent(days);
		System.out.println(dailyRent);
		System.out.println("----------------------");
		
		double insurence = z.Insurence();
		System.out.println("Insurence :"+insurence);
		System.out.println("---------------");
		
		double total = z.Total(dailyRent, insurence);
		System.out.println("Total :"+total);
	}

}
