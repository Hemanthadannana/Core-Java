package com.laguagefundmental;

import java.util.Scanner;

public class PizzaBill {
	


	
	double getPizzaPrice(char size) {

		if(size == 's') {
			 return 70;
		}
		else if(size == 'm') {
			 return 100;	
		}
		else if(size == 'l') {
			 return  150;	
		}
		else {
			return -1;
		}
			
		}
	 
		
		
	
	
	double calaculatePizzaCost(double price,int quantity) {
		return price*quantity;
		
	}
	
	double calculateDeliveryCharge(double distance) {
		if (distance >0 && distance <10) {
			return 70;
		}
		else if (distance >10 && distance <20) {
			return 100;
		}
		else if(distance >20) {
			return 150;
		}
		return -1;
		
		
	}
	
	double calculateFinalBill(double pizzaCost,double deliveryCharge) {
		return pizzaCost+deliveryCharge;
	}
	

	
	
	
	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of pizza :");
		char size = sc.next().charAt(0);
		
		System.out.println("Enter quantity :");
		int quantity = sc.nextInt();
		System.out.println("Enter distance :");
		double distance = sc.nextDouble();
		
		PizzaBill p = new PizzaBill();
		
		double price = p.getPizzaPrice(size);
		
		double pizzaCost = p.calaculatePizzaCost(price, quantity);
		
		double deliveryCharge = p.calculateDeliveryCharge(distance);
		
		double finalBill = p.calculateFinalBill(pizzaCost,deliveryCharge);
		
		//validation
		
		if(size!=('s'|'S') && size!=('m'|'M') && size!=('l'|'L')) {
			System.out.println("Invalid pizza size");
			return;
		}
		
		if(distance<0 | distance >70) {
			System.out.println("Delivery unavailble");
			return;
		}
		
		
		System.out.println("============== PIZZA BILL ==================");
		System.out.println("pizza size :"+size);
		System.out.println("Pizza price :"+price);
		System.out.println("Quantity :"+quantity);
		System.out.println("Pizza cost :"+pizzaCost);
		System.out.println("Delivery charge :"+deliveryCharge);
		System.out.println("Final Bill :"+finalBill);
		
		sc.close();
		
	


	}

}
