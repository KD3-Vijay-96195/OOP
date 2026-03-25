import java.util.Scanner;

class Date
{
	private int day;
	private int month;
	private int year;
	
	public Date()
	{
		this.day = 0;
		this.month = 0;
		this.year = 0;
	}
	
	public int getDay()
	{
		return this.day;
	}
	
	public void setDay(int day)
	{
		this.day = day;
	}
	
	public int getMonth()
	{
		return this.month;
	}
	
	public int getYear()
	{
		return this.year;
	}
	
	public void setMonth(int month)
	{
		this.month = month;
	}
	public void setYear(int year)
	{
		this.year = year;
	}
	
	
}
public class Q3 
{
	public static void main(String[] args)
	{
		Date dt1 = new Date();
		dt1.setDay(10);
		dt1.setMonth(12);
		dt1.setYear(2025);
		
		System.out.println(dt1.getDay()+"/"+dt1.getMonth()+"/"+dt1.getYear());
		
	}

}
