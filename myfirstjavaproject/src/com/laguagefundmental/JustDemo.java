package com.laguagefundmental;

public class JustDemo {
	void display(byte b) {
		System.out.println("byte method");
	}
	void display(int i) {
		System.out.println("int method");
	}
	void display(short s) {
		System.out.println("short method");
	}
	
	public static void main(String[] args) {
		JustDemo d = new JustDemo();
		d.display(127);
	}

}
