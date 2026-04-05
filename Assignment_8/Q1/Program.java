package com.sunbeam;

import java.util.Scanner;

public class Program 
{
	public static Scanner sc = new Scanner(System.in);
	
	public static int menu2()
	{
		System.out.println("0. Go to main menu");
		System.out.println("1. push");
		System.out.println("2. pop");
		System.out.println("3. Display Record");
		System.out.println("4. Display Whole Record");
		System.out.println("enter your choice : ");
		int choice = sc.nextInt();
		return choice;
	}
	
	public static int menuList()
	{
		System.out.println("0. exit");
		System.out.println("1. Fixed Stack");
		System.out.println("2. Growable Stack");
		System.out.println("Enter your choice: ");
		
		int choice = sc.nextInt();
		return choice;
	}
	
	public static void main(String[] args) 
	{
		int choice;
		while((choice = menuList()) != 0)
		{
			Employee emp = new Employee();
			
			switch(choice)
			{
			case 1:
			{
				System.out.println("Enter the size of array : ");
				int size = sc.nextInt();
				Stack stk = new FixedStack(size);
				int choice2;
				System.out.println("Enter your choice : ");
				while((choice2 = menu2()) != 0)
				{
					switch(choice2)
					{
					case 1:
						stk.push();
						break;
					case 2:
						stk.pop();
						break;
					case 3:
						stk.displayRecord();
						break;
					case 4:
						stk.displayFullRecord();
						break;
					}	
				}
				break;
			}
			case 2:
			{
				Stack stk = new GrowableStack();
				int choice2;
				System.out.println("Enter your choice : ");
				while((choice2 = menu2()) != 0)
				{
					switch(choice2)
					{
					case 1:
						stk.push();
						break;
					case 2:
						stk.pop();
						break;
					case 3:
						stk.displayRecord();
						break;
					case 4:
						stk.displayFullRecord();
						break;
					}
				}
				
				
			}
			break;
				
			}
			
			
		}
	}

}














































