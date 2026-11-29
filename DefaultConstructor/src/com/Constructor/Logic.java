package com.Constructor;

public class Logic {

	public void m1() {
		System.out.println("----m1 method----");
	}

	public void m2() {
		System.out.println("----m2 method----");
	}

	public static void main(String[] args) {
		System.out.println("----main method----");
		Logic l = new Logic();
		l.m1();
		l.m2();
	}
}



