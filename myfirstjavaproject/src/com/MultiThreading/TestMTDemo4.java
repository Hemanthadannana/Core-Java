package com.MultiThreading;

public class TestMTDemo4 extends Thread {

	public static void main(String[] args) throws InterruptedException {

		TestMTDemo4 t = new TestMTDemo4();
		t.start();
		for (int i = 0; i <= 5; i++) {
			System.out.println("main" + i);
			Thread.sleep(1000); //1 second --> execute one by one after second
		}
	}

	@Override
	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println("run" + i);
		}
	}

}
