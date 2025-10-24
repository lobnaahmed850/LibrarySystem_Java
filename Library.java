package com.mycompany.librarysystem;

import java.util.Scanner;
public class Library {
     private BookManager bm;
    private UserManager um;
    private BorrowingService bs;
    private Scanner input;
    public Library() {
        bm = new BookManager();
        um = new UserManager();
        bs = new BorrowingService(bm, um);
        input = new Scanner(System.in);
    }
    public int menu() {
	int choise = -1;
	while (choise == -1) {
		System.out.print("Enter your menu choise [1-9]:");
		choise= input.nextInt();
		if (!(choise >= 1 && choise <= 9)) {
                    System.out.println("Invalid option. Try again!");
			choise = -1;
		}
	}
	return choise;
}
    public void run() {
        
	while (true) {
	    int choise = menu();
	    if (choise == 1) {
		int id, quantity;
		String name;
	        System.out.print("Enter book info: ID & name & total quantity: ");
                id=input.nextInt();
                name=input.next();
                quantity=input.nextInt();
                bm.addBooks(new Book(id, name, quantity));
			} 
	    else if (choise == 2) {
                
		String prefix;
		System.out.print("Enter prefix: ");
		prefix=input.next();
		bm.searchByPrefix(prefix);
		}
	    else if (choise == 3) {
		int bookID;
                System.out.print("Enter book ID: ");
                bookID=input.nextInt();
		bs.printWhoBorrowed(bookID);
		}
	    else if (choise == 4)
		bm.printByID();
	    else if (choise == 5) {
		int id;
		String name;
		System.out.print("Enter user name & national ID: ");
                name=input.next();
                id=input.nextInt();
		um.addUsers(new User(name,id));
		}
	    else if (choise == 6) {
		int userID, bookID;
                System.out.print("Enter user ID and book ID: ");
                userID=input.nextInt();
                bookID=input.nextInt();
		bs.userBorrow(userID, bookID);
		}
	    else if (choise == 7) {
		int userID, bookID;
		System.out.print("Enter user ID and book ID: ");
                userID=input.nextInt();
                bookID=input.nextInt();
		bs.userReturn(userID, bookID);
		}
	    else if (choise == 8) 
		um.printByID();
	    else
		break;
		}
        }
}
