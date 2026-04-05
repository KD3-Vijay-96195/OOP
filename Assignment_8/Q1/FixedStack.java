package com.sunbeam;

import java.util.Scanner;

public class FixedStack implements Stack
{
	Scanner sc = new Scanner(System.in);
	private Employee[] emp;
	private int size;
	private int index = 0;
	
	public FixedStack(int size)
	{
		this.size = size;
		emp = new Employee[this.size];
	}
	
	@Override
	public void push()
	{
		if(index < size)
		{
			Employee e = new Employee();
			e.acceptRecord();
			emp[index] = e;
			index++;
		}
			
	}
	
	@Override
	public void displayRecord()
	{
		System.out.println("enter employee id : ");
		int idx = sc.nextInt();
		for(int i = 0; i<index; i++)
		{
			if(emp[i].getId() == idx)
			{
				emp[i].displayRecord();
				return;
			}
		}
		System.out.println("Id does not exist");
	}
	
	@Override
	public void pop()
	{
		if(index > 0)
		{
			emp[--index] = null;
		}
	}
	
	@Override
	public void displayFullRecord()
	{
		for(int i=0; i<index; i++)
		{
			emp[i].displayRecord();
		}
	}

}
