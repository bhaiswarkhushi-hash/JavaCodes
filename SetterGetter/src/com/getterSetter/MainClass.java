package com.getterSetter;

public class MainClass {
	
	public static void main(String[] args) {
		
		Student s = new Student();
		
		//set values for setter methods
		s.setID(101);
		s.setName("Khushi");
		s.setAge(23);
		s.setAddress("PCMC");
		s.setCourse("JAVA");
		s.setFees(64893.23);
		s.setIsPlaced(true);
		
		//get values using getter methods
		System.out.println("ID: " + s.getID());
		System.out.println("Name: " + s.getName());
		System.out.println("Age: " + s.getAge());
		System.out.println("Address: " + s.getAddress());
		System.out.println("Course: " + s.getCourse());
		System.out.println("Fees: " + s.getFees());
		System.out.println("isPlaced: " + s.getIsPlaced());
	}
}
