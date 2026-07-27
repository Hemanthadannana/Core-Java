package com.javaintro;



public class Helloworld {

	static int i = 0;
	
	{
		i++;
	}

	public static void main(String[] args) {
		Helloworld h = new Helloworld();
		Helloworld h1 = new Helloworld();
		
		
		System.out.println("count: "+i);


	}

}


