package com.MultiThreading;


class MyTask extends Thread {

    boolean running = true;

    public void run() {

        while(running) {
        	

        }

        System.out.println("Thread stopped");
    }
}

public class TestMTDemo5 {

    public static void main(String[] args) throws InterruptedException {

        MyTask t1 = new MyTask();

        t1.start();

        Thread.sleep(1000);

        t1.running = false;

        System.out.println("Main thread changed value");
    }
}
