package com.javaintro;

public class User {
	
	static int total_money = 100;
	static int k = 7;
	int bought;
	int remain_money;
	
	void show() {
		bought=(100/7);
		System.out.println("total_pencils_bought :"+bought);
		display();
	}
	void display() {
		remain_money = bought*k;
		System.out.println("Remaining money :"+(total_money-remain_money));
	}
	

	public static void main(String[] args) {
		System.out.println("TotalMoney :"+total_money);
		User s = new User();
		s.show();
		
		

	}

}
