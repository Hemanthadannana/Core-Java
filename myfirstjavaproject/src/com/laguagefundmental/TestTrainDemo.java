package com.laguagefundmental;

public class TestTrainDemo {
	
	String passengerName;
	int age;
	String source;
	String destination;
	int numberofTickets;
	
	static int totalTicketsBought;
	int totalAmount;
	static int price = 500;
	
	static {
		System.out.println("Welcome to Vande Express Thank you for choosing us !!");
		System.out.println("         ");
	}
	
	void bookTicket() {
	
		totalAmount = price*numberofTickets;
		
		totalTicketsBought +=numberofTickets;
	
		
		System.out.println("Your Tickets Are Booked Successfully !!");
		
	
		
	}
	
	void displayBookingDetails() {
		System.out.println("Passenger Name :"+passengerName);
		System.out.println("Age            :"+age);
		System.out.println("Source 	       :"+source);
		System.out.println("Destination    :"+destination);
		System.out.println("No.of Tickets  :"+numberofTickets);
		System.out.println("Total Amount   :"+totalAmount);
		System.out.println("----------------------------");
	}
	static void ticketCounter() {
		
		
		System.out.println("Total Tickets Bought   :"+totalTicketsBought);
		
		System.out.println("Total Amount collected :"+price*totalTicketsBought);
		System.out.println("-------------------------");
		
	}

	public static void main(String[] args) {
		
		TestTrainDemo t = new TestTrainDemo();
		t.passengerName = "Hemanth";
		t.age = 22;
		t.source = "Srikakulam";
		t.destination = "Hyderbad";
		t.numberofTickets = 4;
		
		t.bookTicket();
		t.displayBookingDetails();
	
	
		
		
		TestTrainDemo t1 = new TestTrainDemo();
		t1.passengerName = "Vinod";
		t1.age = 22;
		t1.source = "KPHB";
		t1.destination = "Jedimetla";
		t1.numberofTickets = 3;
		
		t1.bookTicket();
		t1.displayBookingDetails();
		
		
		ticketCounter();
		
		
		
		
		
		
		
		

	}

}











