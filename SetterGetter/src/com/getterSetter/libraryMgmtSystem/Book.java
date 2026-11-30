package com.getterSetter.libraryMgmtSystem;

public class Book {
	
	private int bookId;
	private String bookName;
	private boolean availability;
	private double price;
	
	//setter method
	public void setBookId(int id) {
		bookId = id;
	}
	public void setBookName(String name) {
		bookName = name;
	}
	public void setAvailability(boolean available) {
		availability = available;
	}
	public void setPrice(double cost) {
		price = cost;
	}
	
	//getter method
	public int getBookId() {
		return bookId;
	}
	public String getBookName() {
		return bookName;
	}
	public boolean getAvailability() {
		return availability;
	}
	public double getPrice() {
		return price;
	}
	
	public double bookDiscount() {
		double discountAmount = price * 5 / 100;
	    double price1 = price - discountAmount;
	    return price1;
	}
}
