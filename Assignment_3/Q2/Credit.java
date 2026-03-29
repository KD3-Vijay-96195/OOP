package com.sunbeam;

import java.util.Scanner;

public class Credit 
{
	private int acNum;
	private int balanceAtBeginning;
	private int totalCharged;
	private int totalCredit;
	private int allowedCredit;
	private int newBalance;
	
	public Credit()
	{
		this.acNum = 0;
		this.balanceAtBeginning = 0;
		this.totalCharged = 0;
		this.totalCredit = 0;
		this.allowedCredit = 0;
		this.newBalance = 0;
	}
	
	public void acceptRecord()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("acNum : ");
		this.acNum = sc.nextInt();
		System.out.println("balanceAtBeginning : ");
		this.balanceAtBeginning = sc.nextInt();
		System.out.println("totalCharged : ");
		this.totalCharged = sc.nextInt();
		System.out.println("totalCredit : ");
		this.totalCredit = sc.nextInt();
		System.out.println("allowedCredit : ");
		this.allowedCredit = sc.nextInt();
		setNewBalance();
		sc.close();
	}
	
	
	public int getAllowedCredit()
	{
		return this.allowedCredit;
	}
	
	public int getNewBalance()
	{
		return this.newBalance;
	}
	
	public void setNewBalance()
	{
		this.newBalance = this.balanceAtBeginning + this.totalCharged - this.totalCredit;
	}
	
	public void displayNewBalnce()
	{
		System.out.println("newBalance : "+this.getNewBalance());
	}

}
