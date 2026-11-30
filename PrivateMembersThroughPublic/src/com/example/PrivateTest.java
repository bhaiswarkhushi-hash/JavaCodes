package com.example;

public class PrivateTest {

	private int i;
	private String name;

	// Private parameterized constructor
	private PrivateTest(int num, String studentName) {

		i = num;
		name = studentName;

		System.out.println("---Private parameterized constructor----");
	}

	// Public method
	public void m1() {

		System.out.println("----Public method----");

		PrivateTest pt = new PrivateTest(250, "Kirti");

		System.out.println(pt.i);
		System.out.println(pt.name);
	}

	public static void main(String[] args) {

		// PrivateTest pt = new PrivateTest(50, "Khushi");
		// Cannot create object directly because constructor is private
		//but since it is same class we can

		PrivateTest pt = new PrivateTest(50, "Khushi");

		pt.m1();
	}
}
