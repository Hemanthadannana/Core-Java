package com.oops;

//DTO: Data Transfer Object 
public class Employe {
	
	// here it is default data so we can access outside of the class
//	int eid;
//	String ename;
//	int sal;
	
	
	////here we use private keyword so we cannot access outside so we use getters and setters
	private int eid;
	private String ename;
	private int jercy;
	
	
	public void setEid(int eid) {
		this.eid = eid;
	}
	
	public int getEid() {
		return eid;
	}
	
	public void setEname(String ename) {
		this.ename = ename + " Vcube";  //this is what restricted data controlled data
	}
	
	public String getEname() {
		return ename;
	}

	public void setJercy(int jercy) {
		this.jercy = jercy;
	}
	
	public int getJercy() {
		return jercy;
	}

	
	
	
	
	

}
