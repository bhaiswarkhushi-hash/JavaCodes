package com.AllBlockExample;

public class AllBlock {
                                                                          
	static {
		AllBlock ab2 = new AllBlock();
		ab2.m1();
		System.out.println("---static method---");
	}
	
	AllBlock() {
		System.out.println("---Default constructor---");
	}
	
	{
		System.out.println("---non-static method---");
	}
	
	public void m1() {
		System.out.println("---m1 method---");
		AllBlock ab = new AllBlock();
	}
	 
	public static void main(String[] args) {
		System.out.println("---main method---");
		AllBlock ab1 = new AllBlock();
		ab1.m1();
	}
}
