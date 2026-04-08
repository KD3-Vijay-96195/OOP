package com.sunbeam;

import java.util.Scanner;

public class Book 
{
	private String isbn;
	private double price;
	private String author;
	private int quantity;
	
	public Book()
	{
		
	}

	public Book(String isbn, double price, String author, int quantity) {
		super();
		this.isbn = isbn;
		this.price = price;
		this.author = author;
		this.quantity = quantity;
	}
	
	public void acceptRecord(Scanner sc)
	{
		System.out.println("enter isbn : ");
		this.isbn = sc.next();
		System.out.println("enter price : ");
		this.price = sc.nextDouble();
		System.out.println("enter author : ");
		this.author = sc.next();
		System.out.println("enter quantity : ");
		this.quantity = sc.nextInt();
	}
	
	public void displayRecord()
	{
		System.out.println("isbn : "+this.isbn);
		System.out.println("price : "+this.price);
		System.out.println("author : "+this.author);
		System.out.println("quantity : "+this.quantity);
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "Book [isbn=" + isbn + ", price=" + price + ", author=" + author + ", quantity=" + quantity + "]";
	}
}
