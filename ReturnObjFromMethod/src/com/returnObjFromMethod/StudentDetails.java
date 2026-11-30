package com.returnObjFromMethod;

public class StudentDetails {
	
	public Student getStudent() {
		
		Student s = new Student(101, "Khushi", "pune");
		return s;
	}
	
	public static void main(String[] args) {
		
		StudentDetails sd = new StudentDetails();
		
		Student std = sd.getStudent();
		
		System.out.println("Student Details");
		System.out.println("Roll No: " + std.rollNo);
		System.out.println("Name: " + std.name);
		System.out.println("City: "+ std.city);
	}

}
