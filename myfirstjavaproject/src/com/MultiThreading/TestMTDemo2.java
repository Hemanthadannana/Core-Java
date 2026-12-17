package com.MultiThreading;

public class TestMTDemo2 extends Thread{

	public static void main(String[] args) {

		TestMTDemo2 t = new TestMTDemo2();
		t.start();
		
		for (int i = 0; i <= 10; i++) {
			System.out.println("main" + i);

		}
	

	}
	
	
	@Override
	public void run() {
		for (int i = 0; i <= 10; i++) {
			System.out.println("run" + i);
		}

	}

}
