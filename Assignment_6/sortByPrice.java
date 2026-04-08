package com.sunbeam;

import java.util.Comparator;

public class sortByPrice implements Comparator<Book>
{
	public int compare(Book a, Book b)
	{
		return (int) -(a.getPrice()-b.getPrice());
	}

}
