package com.ParameterizedConstructor.StudentMgmtSystem;

public class College {
	
	 College() {
		Student s = new Student(30, "Rohit", "Ravet", 45.7, 9876543210L, 'A');
		Student s1 = new Student(31, "Sumeet", "PCMC", 56.6, 9579657316L, 'B');
		Student s2 = new Student(32, "Mohit", "PUNE", 89.0, 9876543210L, 'B');
		Student s4 = new Student(30, "Sahil", "Delhi", 93.5, 9876555210L, 'A');
		
		System.out.println("----- Student Details -----");

	    System.out.println(s.rno + " " + s.name + " " + s.address+ " " + s.marks + " " + s.contact + " " + s.grade);
	    System.out.println(s1.rno + " " + s1.name + " " + s1.address+ " " + s1.marks + " " + s1.contact + " " + s1.grade);
	    System.out.println(s2.rno + " " + s2.name + " " + s2.address+ " " + s2.marks + " " + s2.contact + " " + s2.grade);
	    System.out.println(s4.rno + " " + s4.name + " " + s4.address+ " " + s4.marks + " " + s4.contact + " " + s4.grade);
	}
}
	
