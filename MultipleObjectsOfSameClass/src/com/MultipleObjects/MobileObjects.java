package com.MultipleObjects;

public class MobileObjects {
	
	public static void main(String[] args) {

		Mobile m1 = new Mobile("Samsung", "S25", 75000);
		Mobile m2 = new Mobile("Apple", "iPhone 17", 90000);
		Mobile m3 = new Mobile("OnePlus", "13", 65000);

		m1.displayDetails();
		m2.displayDetails();
		m3.displayDetails();
		
	}

}
