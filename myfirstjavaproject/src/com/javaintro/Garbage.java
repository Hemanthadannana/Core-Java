package com.javaintro;

public class Garbage {
	protected void finalize() {
		
	}
	

	public static void main(String[] args) {
		Garbage g = new Garbage();
		Garbage g1 = new Garbage();
		Garbage g2 = new Garbage();
		System.out.println(g.hashCode());
		System.out.println(g1.hashCode());
		g = null;
		System.gc();
		

	}

}
