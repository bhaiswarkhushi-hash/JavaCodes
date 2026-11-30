package com.getterSetter.libraryMgmtSystem;

public class LibraryAdmin {
	
	public static void main(String[] args) {
		
		AllBook b = new AllBook();
		
		b.book1.setBookId(102);
		b.book1.setBookName("Philosophy");
		b.book1.setAvailability(true);
		b.book1.setPrice(250);
		System.out.println("Book ID: " + b.book1.getBookId());
		System.out.println("Book Name: " + b.book1.getBookName());
		System.out.println("Available: " + b.book1.getAvailability());
		System.out.println("Book Price: " + b.book1.getPrice());
		System.out.println("Price after discount: " + b.book1.bookDiscount());
		System.out.println("------------------------------------------");
		
		b.book2.setBookId(203);
		b.book2.setBookName("Treasure");
		b.book2.setAvailability(true);
		b.book2.setPrice(600);
		System.out.println("Book ID: " + b.book2.getBookId());
		System.out.println("Book Name: " + b.book2.getBookName());
		System.out.println("Available: " + b.book2.getAvailability());
		System.out.println("Book Price: " + b.book2.getPrice());
		System.out.println("Price after discount: " + b.book2.bookDiscount());
		System.out.println("------------------------------------------");
		
		b.book3.setBookId(221);
		b.book3.setBookName("Magic");
		b.book3.setAvailability(false);
		b.book3.setPrice(380);
		System.out.println("Book ID: " + b.book3.getBookId());
		System.out.println("Book Name: " + b.book3.getBookName());
		System.out.println("Available: " + b.book3.getAvailability());
		System.out.println("Book Price: " + b.book3.getPrice());
		System.out.println("Price after discount: " + b.book3.bookDiscount());
	}	
}
