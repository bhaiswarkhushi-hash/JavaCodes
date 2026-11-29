package com.Constructor;

public class Default {
	int id;
	String name = "Siddhi";

	Default() {
		System.out.println("---This is default constructor---");
	}

	public void m1() {
		System.out.println("---m1 method---");
		System.out.println("---This is default constructor---");
	}

	public void m2() {
		System.out.println("---m2 method---");
		int rollNo = 30;
		String address = "Pune";
		System.out.println(rollNo);
		System.out.println(address);
	}

	public static void main(String[] args) {
		System.out.println("---main method---");
		Default d = new Default(); // when we create an obj, default constructor automatically gets called
		System.out.println(d.id);
		System.out.println(d.name);
		d.m1();
		d.m2();
	}
}
