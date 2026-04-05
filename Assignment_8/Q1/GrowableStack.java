package com.sunbeam;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GrowableStack implements Stack 
{
	Scanner sc = new Scanner(System.in);
	private Employee[] emp;
	private int index = 0;
	
	public GrowableStack()
	{
		this.emp = new Employee[0];
	}
	
	@Override
	public void push()
	{
		if(emp.length == index)
		{
			Employee[] temp = emp;
		
			emp = new Employee[index+1];
			
			for(int i = 0; i<index; i++)
			{
				emp[i] = temp[i];
			}
		}
		Employee e = new Employee();
		e.acceptRecord();
		emp[index] = e;
		index++;
		
	}
	
	@Override
	public void pop()
	{
		if(index > 0)
		{
			emp[--index] = null;
			Employee[] temp = new Employee[index];
			
			for(int i = 0; i<index; i++)
			{
				temp[i] = emp[i];
			}
			emp = temp;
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
	public void displayFullRecord()
	{
		for(int i=0; i<index; i++)
		{
			emp[i].displayRecord();
		}
	}

}
