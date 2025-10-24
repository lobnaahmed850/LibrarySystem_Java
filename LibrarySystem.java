package com.mycompany.librarysystem;

public class LibrarySystem {
    public static void main(String[] args) {
        System.out.println("Library Menu:");
 System.out.println("1) Add book");
 System.out.println("2) Search books by prefix");
 System.out.println("3) Print who borrowed book by ID");
 System.out.println("4) Print books in ascending order of ID");
 System.out.println("5) Add user");
 System.out.println("6) User borrow book");
 System.out.println("7) User return book");
 System.out.println("8) Print users in ascending order of ID");
 System.out.println("9) Exit");
 Library library= new Library();
        library.run();
    }
}
