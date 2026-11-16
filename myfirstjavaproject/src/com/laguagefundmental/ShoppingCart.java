package com.laguagefundmental;

public class ShoppingCart {
	static String storeName = "Visal mart";
	String customerName;
	String productName;
	double price;
	int quantity;
	double total;
	
	void addProduct(String pname,double pr,int qty) {
		productName = pname;
		price = pr;
		quantity = qty;
		System.out.println("Product added successfully");
		System.out.println("-----------------");
	}
	void calculateTotal(double discount) {
		total = price*quantity;
		discount = (total*discount)/100;                    //(total * discount)/100 --> discount formula
		total = total-discount;
	}
	void displayCart() {
		System.out.println("Store Name :"+storeName);
		System.out.println("Customer Name :"+customerName);
		System.out.println("Product Name :"+productName);
		System.out.println("Price :"+price);
		System.out.println("Quantity :"+quantity);
		System.out.println("Final Amount :"+total);
		System.out.println("------------------------");
	}

	public static void main(String[] args) {
		
		
		ShoppingCart s = new ShoppingCart();
		s.customerName = "Hemanth";

		s.addProduct("Cashewnut",700.0,2);
		s.calculateTotal(5);
		s.displayCart();
		
		ShoppingCart s1 = new ShoppingCart();
		s1.customerName = "Vinod";

		s1.addProduct("Almod",500.0,7);
		s1.calculateTotal(5);
		s1.displayCart();
		

	}

}
