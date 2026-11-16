package com.laguagefundmental;

public class Courier {
	
	String customerName;
	int courierId;
	String source;
	String destination;
	int weight;
	int deliveryAmount;
	
	static int totalcouriers;
	static int totalweight;
	static int totalAmountCollected;
	static int priceperKg = 100;
	
	static{
		System.out.println("Welcome to Quickship Courier !!");
		System.out.println("        ");
	}
	void bookCourier() {
		deliveryAmount = weight*priceperKg;
		totalcouriers++;
		totalweight+=weight;
		totalAmountCollected = totalweight*priceperKg;
		System.out.println("Booking confirmed ");
		System.out.println("-------------------------");
	}
	void displayCourierDetails() {
		System.out.println("Customer Name :"+ customerName);
		System.out.println("CourierId :"+ courierId);
		System.out.println("Source :"+source);
		System.out.println("Destination :"+destination);
		System.out.println("Weight :"+weight);
		System.out.println("Delivery Amount :"+deliveryAmount);
		System.out.println("---------------------------------------");
	}
	static void displayTodaysCollection() {
		System.out.println("Total Couriers Booked :"+totalcouriers);
		System.out.println("Total Weight :"+totalweight);
		System.out.println("Total Amount Collected :"+totalAmountCollected);
	}
	
	

	public static void main(String[] args) {
		
		Courier c1 = new Courier();
		c1.customerName = "Hemanth";
		c1.courierId = 7;
		c1.source = "KPHB";
		c1.destination = "Mosapet";
		c1.weight = 3;
	
		
		c1.bookCourier();
		c1.displayCourierDetails();
		
		Courier c2 = new Courier();
		c2.customerName = "Vinod";
		c2.courierId = 1;
		c2.source = "Mosapet";
		c2.destination = "Jedimetla";
		c2.weight = 4;
	
		
		c2.bookCourier();
		c2.displayCourierDetails();
		
		
		
		displayTodaysCollection();
		

	}

}









