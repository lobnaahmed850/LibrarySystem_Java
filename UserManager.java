package com.mycompany.librarysystem;

import java.util.TreeMap;
public class UserManager {
     private TreeMap<Integer, User > users; //sort User objects values in integer order
   public UserManager() {
       users=new TreeMap<>();
   }
   public void addUsers(User u) {
       users.put(u.getID(), u);
   }
   public User searchByID(int id){
      return users.get(id);
   }
   public void  printWhoBorrowed(int bookID){
       boolean isfound=false;
       for(User u:users.values()){
           if(u.searchBook(bookID)) {
               if (!isfound)
	System.out.println("Users borrowed this book:");
               System.out.print(u.getName()+" ");
               isfound=true;
           }
       }
       System.out.println();
       if(!isfound)
           System.out.println("No users borrowed this book!");
   }
   public void printByID() {
       for(User u:users.values())
           u.print();
       System.out.println();
   }
}
