package com.AccessModifiers2;

import com.AccessModifiers.ProtectedTest;

public class DemoClass extends ProtectedTest {
	
	public static void main(String[] args) {
		
		 // ProtectedTest pt = new ProtectedTest();
		 
		 //since the rule is to make an object of the child class and then access data
		 DemoClass d = new DemoClass();
		 System.out.println(d.pid);
		 System.out.println(d.name);
		 d.m1();
	}

}
