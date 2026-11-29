package com.Constructor;

public class DConstructor {

	int id = 10;
	String name = "Khushi";

	public void m1() {
		System.out.println("----m1 method----");
		DConstructor dc = new DConstructor();
		System.out.println(dc.id);
		System.out.println(dc.name);
	}

	public static void main(String[] args) {
		System.out.println("----main method----");
		DConstructor dc1 = new DConstructor();
		dc1.m1();

	}

}
