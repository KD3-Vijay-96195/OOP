package com.sunbeam;

public class Program 
{
	public static void main(String[] args)
	{
		Credit c1 = new Credit();
		c1.acceptRecord();
		c1.getNewBalance();
		c1.displayNewBalnce();
		if(c1.getNewBalance() > c1.getAllowedCredit())
		{
			System.out.println("Credit Limit Exceeded");
		}
	}

}
