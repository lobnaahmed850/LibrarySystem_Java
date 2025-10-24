package com.mycompany.librarysystem;

import java.util.TreeMap;
public class BookManager {
    private TreeMap<Integer, Book> books; 
    public BookManager() {
        books = new TreeMap<>();
    }
    public void addBooks(Book b) {
        books.put(b.getID(),b);
    }
    public void searchByPrefix(String prefix) {
        boolean isfound=false;
        for(Book b:books.values()) {
            if(b.getName().startsWith(prefix)) {
                if(!isfound) {
                    System.out.println("Books found with such prefix ("+ prefix +") :");
                }
                    b.print();
                    isfound=true;
            }
        }
        if(!isfound)
	 System.out.println("No books found with such prefix!");
    }
    public Book searchByID(int id) {
        return books.get(id);
    }
    public void printByID() {
        for(Book b:books.values())
            b.print();
    }
}
