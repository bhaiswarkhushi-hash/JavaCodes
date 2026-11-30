package com.getterSetter;

public class Student {
	
	 private int id;
	 private String name;
	 private int age;
	 private String address;
	 private String course;
	 private double fees;
	 private boolean isPlaced;
	 
	 //getter setter for id
	 public void setID(int i) {
		 id = i;
	 }
	 public int getID() {
		 return id;
	 }
	 
	 //getter setter for name
	 public void setName(String n) {
		 name = n;
	 }
	 public String getName() {
		 return name;
	 }
	 
	 //getter and setter for age
	 public void setAge(int a) {
		 age = a;
	 }
	 public int getAge() {
		 return age;
	 }
	 
	 //getter setter for address
	 public void setAddress(String ad) {
		 address = ad;
	 }
	 public String getAddress() {
		 return address;
	 }
	 
	 //getter setter for course
	 public void setCourse(String c) {
		 course = c;
	 }
	 public String getCourse() {
		 return course;
	 }
	 
	 //getter setter for fees
	 public void setFees(double f) {
		 fees = f;
	 }
	 public double getFees() {
		 return fees;
	 }
	 
	 //getter setter for isPlaced
	 public void setIsPlaced(boolean p) {
		 isPlaced = p;
	 }
	 public boolean getIsPlaced() {
		 return isPlaced;
	 }
}
