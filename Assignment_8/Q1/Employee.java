package com.sunbeam;

import java.util.Scanner;

public class Employee 
{
	Scanner sc = new Scanner(System.in);
	
	private int id;
	private String name;
	private double salary;
	
	public Employee()
	{
		
	}
	public Employee(int id, String name, double salary)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public void acceptRecord()
	{
		System.out.println("enter id : ");
		this.id = sc.nextInt();
		System.out.println("enter name : ");
		this.name = sc.next();
		System.out.println("enter salary : ");
		this.salary = sc.nextDouble();
	}
	public void displayRecord()
	{
		System.out.println("id : "+this.id);
		System.out.println("name : "+this.name);
		System.out.println("salary : "+this.salary);
	}
	
	public int getId()
	{
		return this.id;
	}
	public void setId(int id)
	{
		this.id = id;
	}
	public String getName()
	{
		return this.name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public double getSalary()
	{
		return this.salary;
	}
	public void setSalary(double salary)
	{
		this.salary = salary;
	}
	
	@Override
	public String toString()
	{
		return String.format("id : %d, name : %s, salary : %f",id,name,salary);
	}
	

}
