package com.sunbeam;

import java.util.Scanner;

public class Q2 
{
	public static boolean palindrome(String str)
	{
		char[] ch = str.toCharArray();
		int left = 0;
		int right = ch.length-1;
		
		while(left<right)
		{
			if(ch[left] != ch[right])
			{
				return false;
			}
			else
			{
				left++;
				right--;
			}
		}
		
		return true;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String : ");
		String str = sc.next();
		System.out.println();
		
		System.out.println("is_palindrome? : "+palindrome(str));
		
		
	}

}








































