package com.sunbeam;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program 
{
	public static Scanner sc = new Scanner(System.in);
	public static List<Book> bookList = new ArrayList<>();
	
	public static void acceptRecord() {
		Book bk = new Book();
		bk.acceptRecord(sc);
		bookList.add(bk);
	}
	
	public static void displayInForwardOrder()
	{
		bookList.forEach(e->System.out.println(e));
	}
	
	public static void displayInReverseOrder()
	{
		for(int i = bookList.size()-1; i>=0; i--)
		{
			bookList.get(i).displayRecord();
		}
	}
	
	public static void deleteBookAtIndex()
	{
		System.out.println("enter book isbn : ");
		String isbn = sc.next();
		bookList.removeIf(bk->bk.getIsbn().equals(isbn));
	}
	
	public static void sortByPriceDescending()
	{
		bookList.sort(new sortByPrice());
		bookList.forEach(e->System.out.println(e));
	}
	public static int menuList()
	{
		System.out.println("0. Exit");
		System.out.println("1. add new book");
		System.out.println("2. display all books in forward order");
		System.out.println("3. display all books in reverse order");
		System.out.println("4. Delete a book");
		System.out.println("5. sort all books by price in descending order");
		System.out.println("enter your choice : ");
		return sc.nextInt();
	}

	
	public static void main(String[] args) {
		
		int choice;
		String[] isbn = new String[1];
		while((choice = menuList()) != 0)
		{
			switch(choice) {
			case 1: //add new Book
				Program.acceptRecord();
				break;
			case 2: //sort in ascending orders
				Program.displayInForwardOrder();
				break;
			case 3: //display all books in reverse order
				Program.displayInReverseOrder();
				break;
			case 4: //delete book at given index
				Program.deleteBookAtIndex();
				break;
			case 5: //sort book by price descending order
				Program.sortByPriceDescending();
				break;
			}
			
			
		}
		
	
	}

}
