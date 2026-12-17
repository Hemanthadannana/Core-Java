package com.MultiThreading;

// in this only single thread called main thread.

public class TestMultiThreadDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println(Thread.currentThread());
		
		for(int i= 0;i<=10;i++) {
			System.out.println("main"+i);
			
		}
		
		System.out.println("main method ended");

	}

}
