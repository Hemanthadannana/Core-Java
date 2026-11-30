package com.oops;

public class TestEmploye {

	public static void main(String[] args) {
		
		Employe e = new Employe();
		
		//here default data so we can access here 
//		e.eid = 7;
//		e.ename = "Dhoni";
//		System.out.println(e.eid);
//		System.out.println(e.ename);
//		System.out.println(e.sal);
		
		
		//here we use private keyword so we cannot access outside so we use getters and setters
		
		e.setEid(1);
		e.setEname("Hemanth");
		e.setJercy(7);
		System.out.println(e.getEid());
		System.out.println(e.getEname());
		System.out.println(e.getJercy());
	}

}
