package Q1.com.app.fruits;

import java.util.Scanner;

public abstract class Fruit 
{
	private String name;
	private String color;
	private double weight;
	private boolean isfresh;
	
	public Fruit()
	{
		
	}
	public Fruit(String name, String color, double weight, boolean isfresh)
	{
		this.name = name;
		this.color = color;
		this.weight = weight;
		this.isfresh = isfresh;
	}
	
	public void acceptRecord()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter color : ");
		this.color = sc.next();
		System.out.println("enter weight : ");
		this.weight = sc.nextDouble();
		this.isfresh = isFresh();
		
	}
	
	@Override
	public String toString()
	{
		return "Name : "+this.name+" color : "+this.color+" weight : "+this.weight+" is fresh? : "+this.isfresh+" taste : "+this.taste()+"\n";
	}
	
	public boolean isFresh()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("is it fresh?(y/n) : ");
		char ch = sc.next().charAt(0);
		
		if(ch =='y')
			return true;
		else
			return false;
		
	}
	
	public void setIsFresh(boolean fresh)
	{
		this.isfresh = fresh;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public void setColor()
	{
		this.color = color;
	}
	public void setWeight()
	{
		this.weight = weight;
	}
	public String getName()
	{
		return this.name;
	}
	public String getColor()
	{
		return this.color;
	}
	public double getWeight()
	{
		return this.weight;
	}
	public boolean getIsFresh()
	{
		return this.isfresh;
	}
	
	public abstract String taste();
	
}




















































