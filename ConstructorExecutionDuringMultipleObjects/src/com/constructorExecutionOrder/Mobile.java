package com.constructorExecutionOrder;

public class Mobile {
	
	Mobile() {
		System.out.println("Mobile constructor is called");
	}

	public static void main(String[] args) {

		System.out.println("Creating first object:");
		Mobile m1 = new Mobile();

		System.out.println("Creating second object:");
		Mobile m2 = new Mobile();

		System.out.println("Creating third object:");
		Mobile m3 = new Mobile();
	
	}
	
}
