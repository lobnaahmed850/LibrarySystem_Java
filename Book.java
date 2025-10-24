package com.mycompany.librarysystem;

public class Book {
     private int id, quantity, borrowed;
    private String name;
public Book(int id, String name, int quantity) { //!instead of readBook function
	this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.borrowed = 0;
}
public int getID() { 
	return id;
}
public String getName() { 
	return name;
}
public int getQuantity() { 
	return quantity;
}
public int getBorrowed() { 
	return borrowed;
}
public int getAvailable() {
	return quantity - borrowed;
}
public boolean borrowCopy() {
	if (quantity <= borrowed)
		return false;
	borrowed++;
	return true;
}
public void returnCopy() {
	if (borrowed>0)
		borrowed--;
}
public void print() {
	System.out.println("ID = " + id + " ,name = " + name + " ,total quantity = " + quantity + " ,total borrowed = " + borrowed);
}
}
