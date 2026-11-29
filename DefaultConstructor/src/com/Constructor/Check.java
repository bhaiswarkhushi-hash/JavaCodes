package com.Constructor;

public class Check {

	int id;
	String name;

	public void m1() {
		System.out.println("----m1 method----");
		Check c = new Check();
		System.out.println(c.id);
		System.out.println(c.name);
	}

	public static void main(String[] args) {
		System.out.println("----main method----");
		Check c1 = new Check();
		c1.m1();

	}

}
