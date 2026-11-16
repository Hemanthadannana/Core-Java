package com.logicalstatements;

import java.util.Scanner;

public class SwitchPoc1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("**********Welcome to Hemanth's Restaruent***********");
		System.out.println(" ");
		System.out.println("Order Please !!");
		
		String yn = "";
		double totalPrice = 0;
		do {
			
			System.out.println("Enter category :");
			String catg = sc.nextLine();
			
			
			switch(catg) {
			
			
			case "non veg"->{
				
				String nyn = "";
				double totalNv = 0;
				do {
					nonVegMenu();
					System.out.println("Enter Non_Veg Item :");
					int  nvitem = sc.nextInt();
					
				
					
					switch(nvitem) {
					
					case 1 -> {
					    System.out.println("Chicken 65 Rs.220");

					    double chicken65Price = 220;
					    totalNv = totalNv + chicken65Price;
					}
					
					case 2 -> {
					    System.out.println("Chicken Biryani Rs.280");

					    double chickenBiryaniPrice = 280;
					    totalNv = totalNv + chickenBiryaniPrice;
					}
					
					
					case 3 -> {
					    System.out.println("Mutton Biryani Rs.380");

					    double muttonBiryaniPrice = 380;
					    totalNv = totalNv + muttonBiryaniPrice;
					}
					
					case 4 -> {
					    System.out.println("Chicken Lollipop Rs.260");

					    double chickenLollipopPrice = 260;
					    totalNv = totalNv + chickenLollipopPrice;
					}
					
					case 5->{
						System.out.println("Mogalay Biryani Rs.300");
						
						double mogalPrice = 300;
						totalNv = totalNv+mogalPrice;
					}
					
					case 6 -> {
					    System.out.println("Fish Fry Rs.250");

					    double fishFryPrice = 250;
					    totalNv = totalNv + fishFryPrice;
					}
					
					case 7->{
						System.out.println("water bottle price Rs.20");
						double wbPrice = 20;
						totalNv = totalNv+wbPrice;
					}
					
					default -> System.out.println("oops !! Invalid Item");
					
					}
					
					System.out.println("Do you continue non veg..?! if yes clicke Y if no click N");
					nyn = sc.next();
					sc.nextLine();
					
				}while(nyn.equalsIgnoreCase("y"));
				
				System.out.println("Total  Non vegBill :"+totalNv);
				totalPrice = totalPrice+totalNv;
				System.out.println("Exit from Non veg");
			
			}
			
			
			
			
			
			case "veg"->{
				vegMenu();
				
				String vyn = "";
				double totalv = 0;
				
				
				do {
//					vegMenu();
					System.out.println("Enter Veg Item :");
					int item = sc.nextInt();
					
					switch(item) {
					
					case 1 -> {
					    System.out.println("Veg Manchuria Rs.180");

					    double vegManchuriaPrice = 180;
					    totalv = totalv + vegManchuriaPrice;
					}
					
					case 2 -> {
					    System.out.println("Gobi Manchuria Rs.170");

					    double gobiManchuriaPrice = 170;
					    totalv = totalv + gobiManchuriaPrice;
					}
					
					case 3 -> {
					    System.out.println("Veg Biryani Rs.200");

					    double vegBiryaniPrice = 200;
					    totalv = totalv + vegBiryaniPrice;
					}
					
					case 4 -> {
					    System.out.println("Veg Noodles Rs.160");

					    double vegNoodlesPrice = 160;
					    totalv = totalv + vegNoodlesPrice;
					}
					
					case 5 -> {
					    System.out.println("Paneer Tikka Rs.240");

					    double paneerTikkaPrice = 240;
					    totalv = totalv + paneerTikkaPrice;
					}
					
					default -> System.out.println("oops !! Invalid Item");
					
					
					}
					
					System.out.println("Do you want to continue with veg items..?click Y or else N");
					vyn = sc.next();
				}while(vyn.equalsIgnoreCase("y"));
				
				System.out.println("Total veg Bill :"+totalv);
				totalPrice = totalPrice+totalv;
				System.out.println("Exit from veg");
			}
			
			default -> System.out.println("Invalid category");
			}
			
			System.out.println("Do you want to continue with Category click Y for yes N for no :");
			yn = sc.next();
			sc.nextLine();
			
			sc.close();
			
			
			
		}while(yn.equalsIgnoreCase("y"));
		
		System.out.println("Total Bill :"+totalPrice);
		
		System.out.println(" ");
		
		System.out.println("   Please pay your bill here:  ");
		
		System.out.println("█████████████████████████");
		System.out.println("██ ▄▄▄▄▄ █▀█ █ ▄▄▄▄▄ ██");
		System.out.println("██ █   █ █▀▀▄█ █   █ ██");
		System.out.println("██ █▄▄▄█ █ ▄▀█ █▄▄▄█ ██");
		System.out.println("██▄▄▄▄▄▄▄█▄█▄█▄▄▄▄▄▄▄██");
		System.out.println("██ ▄█▀▄ ▄▀█▄▀▀▄▀█▄█▄ ██");
		System.out.println("██▀▄█ ▀█▄▄ ▄█▀█ ▄▀▄▀ ██");
		System.out.println("██ ▄▄▄▄▄ █▄▀█ ▄█ ▄▄▄ ██");
		System.out.println("██ █   █ █ ▀▄▀▄█ █   ██");
		System.out.println("██ █▄▄▄█ █▄▀█▄▄█ █▄▄▄██");
		System.out.println("██▄▄▄▄▄▄▄█▄▄▄▄▄█▄▄▄▄▄██");
		System.out.println("█████████████████████████");
		
		
		System.out.println("      Thank you for visiting ❤️       ");
		

	}
	
	static void nonVegMenu() {
		System.out.println("--------- NON-VEG Menu ---------");
		System.out.println("1.chicken 65      : Rs.220");
		System.out.println("2.chicken biryani : Rs.280");
		System.out.println("3.mutton biryani  : Rs.380");
		System.out.println("4.chicken lollipop: Rs.260");
		System.out.println("5.mogalay biryani : Rs.300");
		System.out.println("6.fish fry        : Rs.250");
		System.out.println("-----------------------------");
	}
	
	static void vegMenu() {
		System.out.println("------- VEG Menu ---------");
		System.out.println("1.Veg Manchuria    : Rs.180");
		System.out.println("2.Gobi Manchuria   : Rs.170");
		System.out.println("3.Veg Biryani      : Rs.200");
		System.out.println("4.Veg Noodles      : Rs.160");
		System.out.println("5.Paneer Tikka     : Rs.240");
		System.out.println("----------------------------");
	}

}
