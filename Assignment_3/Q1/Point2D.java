package com.app.geometry;

import java.util.Scanner;



public class Point2D 
{
	Scanner sc = new Scanner(System.in);
	
	private int xpos;
	private int ypos;
	
	public Point2D()
	{
		
	}
	public Point2D(int xpos, int ypos)
	{
		this.xpos = xpos;
		this.ypos = ypos;
	}
	
	public int getXpos()
	{
		return this.xpos;
	}
	
	public int getYpos()
	{
		return this.ypos;
	}
	
	public void acceptRecord()
	{
		System.out.println("xpos : "+xpos);
		this.xpos = sc.nextInt();
		
		System.out.println("ypos : "+ypos);
		this.ypos = sc.nextInt();
	}
	
	public String getDetails()
	{
		return "x"+this.xpos+"y"+this.ypos;
		
	}
	
	public boolean isEqual(Point2D other)
	{
		if(this.xpos == other.xpos && this.ypos == other.ypos)
			return true;
		else
			return false;
	}
	
	public double calculateDistance(Point2D p2)
	{
		double distance = Math.sqrt(Math.pow((this.getXpos()-p2.getXpos()), 2) + Math.pow((this.getYpos()-p2.getYpos()),2));
		return distance;
		
	}

}
