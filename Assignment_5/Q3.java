package com.sunbeam;

import java.util.Scanner;

public class Q3 
{
	public static int wordCount(String str)
	{
		str = str.trim();
		
		if(str.isEmpty())
			return 0;
		
		String[] s = str.split("\\s+");
		
		return s.length;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string : ");
		String str = sc.nextLine();
		System.out.println("word count : "+wordCount(str));
		
	}
	

}
