package com.MultiThreading;


//yield() method tells that it pause the current thread, and same priority thread ni execute avvamani cheptundi.
public class TestMTDemo3 extends Thread{

	public static void main(String[] args) {
		
		TestMTDemo3 t = new TestMTDemo3();
		t.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("main" + i);

		}
		
	}
	
	@Override
	public void run() {
		for (int i = 0; i <= 10; i++) {
			System.out.println("run" + i);
			Thread.yield();
		}
	}

	

}
