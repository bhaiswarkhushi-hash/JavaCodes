package com.AllBlockExample;

public class ex1 {

	static {
		System.out.println("---static block---");
	}
	
	{
		System.out.println("---non-static method---");
	}
	
	ex1() {
		System.out.println("---Default constructor---");
	}
	
	public static void main(String[] args) {
		System.out.println("start");
		new ex1();
		new ex1();
	}
}
