package com.laguagefundmental;

public class CountofObjects {
	
	static int count = 0;
	
	
	//by constructor
//	CountofObjects(){
//		count++;
//		
//	}
	
	// by instance blockj
	{
		count++;
	}

	

	public static void main(String[] args) {
		CountofObjects c = new CountofObjects();
		CountofObjects c1 = new CountofObjects();
		CountofObjects c2 = new CountofObjects();
		CountofObjects c3 = new CountofObjects();
		CountofObjects c4 = new CountofObjects();
		System.out.println("count :"+count);
		

	}

}
