package com.laguagefundmental;

public class TicketBooking {
	static String theatreName = "PVC";
	String movieName;
	String seatNumber;
	boolean booked;
	
	void bookTicket() {
		booked = true;
	}
	void cancelTicket() {
		booked = false;
		
	}
	void displayTicketDetails() {
		
		System.out.println("Movie Name :"+movieName);
		System.out.println("SeatNumber :"+seatNumber);
		System.out.println("Booking Status :"+(booked ? "Booked":"Notbooked"));
		System.out.println("Theatre Name :"+theatreName);
		System.out.println("------------------------------");
		
	}
	static void changeTheatreName() {
		theatreName = "INOX";
	}

	public static void main(String[] args) {
		TicketBooking t = new TicketBooking();
		t.movieName = "Dukudu";
		t.seatNumber = "M27";
		
		TicketBooking t1 = new TicketBooking();
		t1.movieName = "Peddi";
		t1.seatNumber = "A7";
		
		System.out.println("Before Booking");
		t.displayTicketDetails();
		t1.displayTicketDetails();
		
		t.bookTicket();
		t1.cancelTicket();
		
		changeTheatreName();
		System.out.println("After Booking");
		t.displayTicketDetails();
		t1.displayTicketDetails();
		
	
	
		
		
		

	}

}
