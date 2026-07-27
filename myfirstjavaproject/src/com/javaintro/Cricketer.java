package com.javaintro;

public class Cricketer {
	
	static int countryId;           //static variables
	static String countryName;
	
	int jercyNumber;                 //instance variables
	String cricketerName;
	int age;
	
	static int a = 10;
	static {
		System.out.println("Welcome to java World !");
	}

	public static void main(String[] args) {
		System.out.println("Main method started !");
		System.out.println("Welcome to Indian Cricket Team !");
		countryId = 91;
		countryName = "India";
		
		Cricketer msd = new Cricketer();  
		
		msd.jercyNumber = 7;
		msd.cricketerName = "Dhoni";
		msd.age = 45;
		
		System.out.println("------object1------");
		System.out.println("CountryId :" +countryId);
		System.out.println("CountryName :" +countryName);
		System.out.println("JercyNumber :" +msd.jercyNumber);
		System.out.println("CricketerName :" +msd.cricketerName);
		System.out.println("Age :"+msd.age);
		System.out.println("--------------------------------------");
		
		System.out.println("------object2------");
		Cricketer vk = new Cricketer();
		vk.jercyNumber = 18;
		vk.cricketerName = "Virat Kohli";
		vk.age = 38;
		System.out.println("CountryId :" +countryId);
		System.out.println("CountryName :" +countryName);
		System.out.println("JercyNumber :" +vk.jercyNumber);
		System.out.println("CricketerName :" +vk.cricketerName);
		System.out.println("Age :" +vk.age);
		System.out.println("-------------------------------------");
		
		System.out.println("-----object3-------");
		Cricketer rohit = new Cricketer();
		rohit.jercyNumber = 45;
		rohit.cricketerName = "Rohit Sharma";
		rohit.age = 37;
		System.out.println("CountryId :" +countryId);
		System.out.println("CountryName :" +countryName);
		System.out.println("JercyNUmber :" +rohit.jercyNumber);
		System.out.println("CricketerName :" +rohit.cricketerName);
		System.out.println("Age :" +rohit.age);
		System.out.println("-------------------------------------");
		
		
		System.out.println("-----object4-------");
		Cricketer cricketer = new Cricketer();
		cricketer.jercyNumber = 1;
		cricketer.cricketerName = "KL rahul";
		cricketer.age = 34;
		System.out.println("CountryId :" +countryId);
		System.out.println("CountryName :" +countryName);
		System.out.println("JercyNumber :" +cricketer.jercyNumber);
		System.out.println("CricketerName :" +cricketer.cricketerName);
		System.out.println("Age :" +cricketer.age);
		
		
		System.out.println("-----object5-------");
		Cricketer shreyas = new Cricketer();
		shreyas.jercyNumber = 38;
		shreyas .cricketerName = "Shreyas";
		shreyas .age = 30;
		System.out.println("CountryId :" +countryId);
		System.out.println("CountryName :" +countryName);
		System.out.println("JercyNumber :" +shreyas .jercyNumber);
		System.out.println("CricketerName :" +shreyas .cricketerName);
		System.out.println("Age :" +shreyas .age);
		
		
		System.out.println("-----object6-------");
		Cricketer bhumra = new Cricketer();
		bhumra.jercyNumber = 93;
		bhumra.cricketerName = "Bhumra";
		bhumra.age = 35;
		System.out.println("CountryId :" +countryId);
		System.out.println("CountryName :" +countryName);
		System.out.println("JercyNumber :" +bhumra.jercyNumber);
		System.out.println("CricketerName :" +bhumra.cricketerName);
		System.out.println("Age :" +bhumra.age);
		
			

	}
		

}
