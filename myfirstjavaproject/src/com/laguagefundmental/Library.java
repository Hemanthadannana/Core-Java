package com.laguagefundmental;

public class Library {
	static String libraryName = "ABC";
	static String librarianname = "Hemanth";
	
	
	int bookId;
	String booktitle;
	String authorName;
	int availablecopies;
	
	static void displayLibrary() {
		System.out.println("LibraryName :"+libraryName);
		System.out.println("LibrarianName :"+librarianname);
		
	}
	
	static void changeName() {
		librarianname = "vinod";
		System.out.println("After Change LibrarinName :"+librarianname);
		
	}
	
	void issueBook() {
		availablecopies--;
		System.out.println("IssueBooks :"+availablecopies);
	}
	void displayBook() {
		
		System.out.println("Book Id :"+bookId);
		System.out.println("Book Title :"+booktitle);
		System.out.println("AuthorName :"+authorName);
		System.out.println("Available Copies :"+availablecopies);
		issueBook();
		System.out.println("---------------------------------------");
		
	}

	public static void main(String[] args) {
		
		Library l = new Library();
		l.bookId = 101;
		l.booktitle = "Motivation";
		l.authorName = "APJ";
		l.availablecopies = 20;
		
		l.displayLibrary();
		l.displayBook();
		
		
		
		
		Library l1 = new Library();
		
		l1.bookId = 123;
		l1.booktitle = "Success";
		l1.authorName = "Martin";
		l1.availablecopies = 10;
		changeName();
		
		l1.displayBook();
		
		
		
		
		
		
	
		
	

	}

}











