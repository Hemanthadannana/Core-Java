package com.laguagefundmental;

public class DigitalWatch {
	String brandName;
	String watchType;
	int hours;
	int minutes;
	int seconds;
	int price;

	void disaplyTime() {

		System.out.println("Display Time :" + hours + ":" + minutes + ":" + seconds);
	}

	void disaplyWatchDetails() {
		System.out.println("Brand Name :" + brandName);
		System.out.println("Watch Type :" + watchType);
		System.out.println("Time :" + hours + ":" + minutes + ":" + seconds);
		System.out.println("Price :" + price);
		System.out.println("---------------------------");
	}

	void updatehour() {
		hours++;

	}

	void updateminutes() {
		minutes += 5;

	}

	public static void main(String[] args) {

		DigitalWatch d = new DigitalWatch();

		d.brandName = "Titan";
		d.watchType = "smart watch";
		d.hours = 23;
		d.minutes = 45;
		d.seconds = 30;
		d.price = 1999;

		d.disaplyTime();
		d.disaplyWatchDetails();

		d.updatehour();
		d.updateminutes();
		d.disaplyWatchDetails();

	}

}
