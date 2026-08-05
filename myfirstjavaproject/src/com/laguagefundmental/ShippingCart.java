package com.laguagefundmental;

public class ShippingCart {
	int items;
	double totalAmount;
	String orderPlaced;
	
	static String website = "Pizzahut";
	
	void addItem() {
		items++;
//		System.out.println("Item added to cart :"+items);
		
	}
	void placeorder() {
//		System.out.println("Placed :"+orderPlaced);
	}
	void displayCart() {
		System.out.println("Website Name :"+ website);
		System.out.println("Number of Items :"+ items);
		System.out.println("Total Amount :"+ totalAmount);
		System.out.println("Order Status :"+ orderPlaced);
		System.out.println("-------------------");
	}
	static void changeWebsite() {
		website = "KFC";
	}
	static void displayWebsite() {
		System.out.println("Website Name :"+ website);
	}

	public static void main(String[] args) {
		ShippingCart s =new ShippingCart();
		s.items = 2;
		s.totalAmount = 199.0;
	
		
		ShippingCart s1 = new ShippingCart();
		s1.items = 3;
		s1.totalAmount = 299.0;

		System.out.println("Before ");
		s.displayCart();
		
		s1.displayCart();
		
		s.orderPlaced = "Yes";
		s1.orderPlaced = "yes";
		s.placeorder();
		s1.placeorder();
		
		s1.addItem();
		
		changeWebsite();
		System.out.println("After ");
		s.displayCart();
		s1.displayCart();	
		
		

	}

}
