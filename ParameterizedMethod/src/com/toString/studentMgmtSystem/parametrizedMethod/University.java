package com.toString.studentMgmtSystem.parametrizedMethod;

public class University {
	
	public void displayStudent(Student s) {
		//data printed
		System.out.println("----Single Student Data----");
        System.out.println(s);
    }
	public void displayAllStudent(AllStudent all) {
		System.out.println("----All Student Data----");
		System.out.println(all);   
    }
	public static void main(String[] args) {
		College college = new College();
		college.addStudent();   
		college.addAllStudent();
	}
}
