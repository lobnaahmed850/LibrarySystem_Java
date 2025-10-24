package com.mycompany.librarysystem;


public class BorrowingService {
    private UserManager um;
    private BookManager bm;
    public BorrowingService(BookManager bm, UserManager um) {
		this.bm = bm;
                this.um = um;
	}
    public void userBorrow(int userID, int bookID) {
        User user = um.searchByID(userID);
        Book book = bm.searchByID(bookID);
        if (user == null) {
	System.out.println("User with ID " + userID + " not found!");
	return;
        }
        if (book == null) {
	System.out.println("Book with ID " + bookID + " not found!");
	return;
}
        if(book.getAvailable()== 0) {
            System.out.println("Sorry, no copies available!");
            return;
        }
        user.borrowCopy(bookID);
        book.borrowCopy();
    }
    public void userReturn(int userID,int bookID){
        User user = um.searchByID(userID);
        Book book = bm.searchByID(bookID);
        if (user == null) {
	System.out.println("User with ID " + userID + " not found!");
	return;
        }
        if (book == null) {
	System.out.println("Book with ID " + bookID + " not found!");
	return;
}
        if(!user.searchBook(bookID)) {
            System.out.println("User didn't borrow this book!");
            return;
        }
        user.returnCopy(bookID);
        book.returnCopy();
    }
    public void printWhoBorrowed(int bookID) {
        um.printWhoBorrowed(bookID);
    }
}
