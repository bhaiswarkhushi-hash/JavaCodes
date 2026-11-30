package com.AccessModifiers;

public class ProtectedTest {
	
	//What will be the access modifier of ProtectedTest class? ---> same as the access modifier of that class i.e. public (in this case) 
	
	protected ProtectedTest() {
		System.out.println();
	}
	
	protected int pid = 200;
	
	protected String name = "Khushi";
	
	protected void m1() {
		
		System.out.println("---protected m1 method---");
	}
	
	public static void main(String[] args) {
		ProtectedTest pt = new ProtectedTest();
		System.out.println(pt.pid+" "+pt.name);
		pt.m1();
		
	}

}
