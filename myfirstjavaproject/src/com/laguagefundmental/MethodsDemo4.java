package com.laguagefundmental;
import java.util.Scanner;


public class MethodsDemo4 {

	public static void main(String[] args) {
		
		System.out.println("main method started ");
		
		Scanner sc = new Scanner(System.in);
//		System.out.println("enter voterid :");
//		int vid = sc.nextInt();
//		System.out.println("enter votername :");
//		String vname = sc.next();
//		System.out.println("Enter gender :");
//		char gender = sc.next().charAt(0);
//		System.out.println("---------------------------");
//		
//		System.out.println("entrt pid :");
//		int pid = sc.nextInt();
//		System.out.println("enter name :");
//		String pname = sc.next();
//		System.out.println("-------------------------");
//		
//		System.out.println("enter oid: ");
//		int oid = sc.nextInt();
//		sc.nextLine();
//		System.out.println("enter oname :");
//		String name = sc.nextLine();
//		System.out.println("enter price :");
//		float price = sc.nextFloat();
//		System.out.println("enter quantity :");
//		short qnty = sc.nextShort();
//		System.out.println("enter status :");
//		boolean isconfirmed = sc.nextBoolean();
//		System.out.println("--------------------");
		
//		System.out.println("enter food amount :");
//		float fa = sc.nextFloat();
//		System.out.println("enter tax :");
//		double tax = sc.nextDouble();
//		System.out.println("paid or not :");
//		boolean paid = sc.nextBoolean();
//		System.out.println("-------------");
		
//		System.out.println("enter a");
//		int a = sc.nextInt();
//		System.out.println("enter b");
//		float b = sc.nextFloat();
//		System.out.println("----------");
		
//		System.out.println("enter a");
//		byte a = sc.nextByte();
//		System.out.println("enter b");
//		short b = sc.nextShort();
//		System.out.println("----------");
		
//		dif(a,b);
//		mul(3,21.0f);
//		div(24,5);
//		mod(123,10);
		
		System.out.println("enter name :");
		String name = sc.nextLine();
//	
//		display(name);
		displayName(name);
		
		
		
		
//		
		
		MethodsDemo4 m = new MethodsDemo4();
//		getVoter_Info(vid,vname,gender);
//		m.patient_Info(pid,pname);
//		m.onlineDelivery(oid,name,price,qnty,isconfirmed);
//		m.restaruentBill(fa, tax, paid);
//		add(a,b);
		
		
		System.out.println("main method ended ");
	
	}
	
	static void getVoter_Info(int id,String name,char g) {
		System.out.println("Voter info");
		System.out.println("Id :"+id);
		System.out.println("Name :"+name);
		System.out.println("gender :"+g);
		System.out.println("-----------------");
	}
	
	void patient_Info(int id,String name) {
		System.out.println("Patient info");
		System.out.println("Id :"+id);
		System.out.println("Name :"+name);
		System.out.println("-----------------");
	}
	
	void onlineDelivery(int id,String name,double price,short qnty,boolean b) {
		System.out.println("shopping info");
		System.out.println("oId :"+id);
		System.out.println("oname :"+name);
		System.out.println("price :"+price);
		System.out.println("quantity :"+qnty);
		System.out.println("delivered :"+b);
		
	}
	
	static void restaruentBill(float foodAmount,double tax,boolean paid) {
		System.out.println("Restaruent :");
		System.out.println("food bill :"+foodAmount);
		System.out.println("Tax :"+(foodAmount*tax)/100);
		System.out.println("Paid :"+paid);
	}
	
	static void add(int a,float b) {
		System.out.println(a+b);
	}
	static void dif(byte a,short b) {
		System.out.println(a-b);
	}
	static void mul(int a,float b) {
		System.out.println(a*b);
	}
	static void div(int a,double b) {
		System.out.println(a/b);
	}
	static void mod(int a,float b) {
		System.out.println(a%b);
	}
	
	static void display(String name) {
		System.out.println(name.charAt(0));
		System.out.println(name.charAt(1));
		System.out.println(name.charAt(2));
		System.out.println(name.charAt(3));
		System.out.println(name.charAt(4));
		System.out.println(name.charAt(5));
		System.out.println(name.charAt(6));
		System.out.println(name.charAt(7));
		System.out.println(name.charAt(8));
		System.out.println(name.charAt(9));
	}
	
	static void displayName(String name) {
		for(int i=0;i<name.length();i++) {
			System.out.println(name.charAt(i));
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
