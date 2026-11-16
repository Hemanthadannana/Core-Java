package com.laguagefundmental;
import java.util.Scanner;

public class MethodsDemo3 {

	public static void main(String[] args) {
		System.out.println("Main method startedn");
		Scanner sc = new Scanner(System.in);       //scanner class --> user input 
		
		System.out.println("Enter sid :");
		int sid = sc.nextInt();
		System.out.println("Enter sname :");
		String sname = sc.next();
		System.out.println("------------------");
		
//		System.out.println(sid);
//		System.out.println(sname);
		
		System.out.println("Enter eid :");
		int eid = sc.nextInt();
		System.out.println("Enter ename :");
		String ename = sc.next();
		System.out.println("------------------");
		
		System.out.println("Enter student name :");
		String stname = sc.next();
		System.out.println("Enter tmarks :");
		int tmarks = sc.nextInt();
		System.out.println("Enter emarks :");
		int emarks = sc.nextInt();
		System.out.println("Enter hmarks :");
		int hmarks = sc.nextInt();
		System.out.println("----------------");
		
		System.out.println("Enter Product id:");
		int pid = sc.nextInt();
		System.out.println("Enter Product name :");
		String pname = sc.next();
		System.out.println("Enter price:");
		double price = sc.nextDouble();
		System.out.println("---------------");
		
		System.out.println("Enter ph number :");
		long number = sc.nextLong();
		System.out.println("Enter brand :");
		String brand = sc.next();
		System.out.println("----------------");
		
		
		getStudent_Info(sid,sname);
		getEmploye_Info(eid,ename);
		getStudentMarks(stname,tmarks,emarks,hmarks);   //here we can give arguments as scanner , not method parametors
		getProduct_Info(pid,pname,price);
		getMobile_Info(number,brand);
		

	}
	
	static void getStudent_Info(int id,String name) {
		System.out.println("student Info");
		System.out.println("Student id :"+id);
		System.out.println("Student name :"+name);
		System.out.println("------------------");
	}
	static void getEmploye_Info(int id,String name) {
		System.out.println("employe info");
		System.out.println("Employe Id :"+id);
		System.out.println("Employe name :"+name);
		System.out.println("---------------------");
	}
	static void getStudentMarks(String name,int tmarks,int emarks,int hmarks) {
		System.out.println("Student Marks :");
		System.out.println("Student Name :"+name);
		System.out.println("Telugu marks :"+tmarks);
		System.out.println("English marks :"+emarks);
		System.out.println("Hindi marks :"+hmarks);
		System.out.println("---------------------");
	}
	static void getProduct_Info(int pid,String pname,double price) {
		System.out.println("Product Details ");
		System.out.println("Product id :"+pid);
		System.out.println("product name :"+pname);
		System.out.println("Price :"+price);
		System.out.println("----------------");
	}
	static void getMobile_Info(long number,String brand) {
		System.out.println("Mobile info :");
		System.out.println("Ph number:"+number);
		System.out.println("Brand :"+brand);
		System.out.println("----------------");
	}

}
