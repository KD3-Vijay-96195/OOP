package tester;

import java.util.Scanner;

import com.app.geometry.Point2D;

public class TestPoint 
{
	Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args)
	{
		System.out.println("enter the details of two point : ");
		Point2D p1 = new Point2D();
		Point2D p2 = new Point2D();
		
		p1.acceptRecord();
		p1.getDetails();
		p2.acceptRecord();
		p2.getDetails();
		if(p1.isEqual(p2))
		{
			System.out.println("same");
		}
		else
		{
			System.out.println("Not Same");
			System.out.println("Distance : "+p1.calculateDistance(p2));
			
		}
			
	}

}
