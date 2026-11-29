package com.ParameterizedConstructor.stMaSyPractise;

public class College {
	
	 int collegeId;
	    String collegeName;

	    College() {
	        collegeId = 107;
	        collegeName = "DYP";

	        // Create one student
	        Student s = new Student(101, "Khushi", "Pune");

	        // Create three students
	        Student n = new Student(102, "Nitin", "Mumbai");
	        Student st = new Student(103, "Santosh", "Pune");
	        Student p = new Student(104, "Pankaj", "Nashik");

	        // Pass all Student objects to AllStudent
	        AllStudent all = new AllStudent(n, st, p);

	        // Call University class and access its methods
	        University u = new University();

	        System.out.println("------Single Student Details------");
	        u.displayStudent(s);

	        System.out.println("-------All Student Details--------");
	        u.displayAllStudent(all);

	        System.out.println("College ID: " + collegeId);
	        System.out.println("College Name: " + collegeName);
	    }

}
