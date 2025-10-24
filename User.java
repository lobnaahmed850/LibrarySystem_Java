package com.mycompany.librarysystem;

import java.util.LinkedList;
public class User {
    // class contains LinkedList of borrowed books by user
    private int id;
    private String name;
    private LinkedList<Integer> borrowedBooks;
	public User(String name, int id) { 
		this.name = name;
                this.id = id;
                this.borrowedBooks= new LinkedList<>();
	}
	public int getID() { 
		return id;
	}
	public String getName() { 
		return name;
	}
	public void print() {
		System.out.println( "User: " + name + " ,ID: " + id + " ,total borrowed books ids: "+borrowedBooks);
	}
	public void borrowCopy(int ID){
            borrowedBooks.add(ID);
	}
	public void returnCopy(int ID) {
            borrowedBooks.remove((Integer) ID);
	}
	public boolean searchBook(int ID) {
            return borrowedBooks.contains(ID);
	}
    
}
