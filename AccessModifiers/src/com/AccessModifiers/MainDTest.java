package com.AccessModifiers;

public class MainDTest {
	
	 public static void main(String[] args) {

	        // Creating object of another class
	        DefaultTest dt = new DefaultTest(50, "Khushi");

	        // Accessing default variables
	        System.out.println(dt.i);
	        System.out.println(dt.name);

	        dt.m1();
	        
	     ProtectedTest pt = new ProtectedTest();
	   	 System.out.println(pt.pid);
	   	 System.out.println(pt.name);
	   	 pt.m1();
	    }
	 
	
}
