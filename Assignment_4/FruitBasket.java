package Q1.com.app.fruits;

import java.util.Scanner;

public class FruitBasket 
{
	
	static Scanner sc = new Scanner(System.in);
	public static int menuList()
	{	
		int choice;
		System.out.println("0. Exit");
		System.out.println("1. Add Mango");
		System.out.println("2. Add Orange");
		System.out.println("3. Add Apple");
		System.out.println("4. Display names of all the  fruits in the basket");
		System.out.println("5. Display all the details of all fruits in the basket");
		System.out.println("6. display taste of all  stale(not fresh) fruits in the basket");
		System.out.println("7. mark a fruit as stale");
		System.out.println("8. mark all the sour fruits stale");
		System.out.println();
		
		System.out.println("Enter your choice :  ");
		choice = sc.nextInt();
		return choice;
	}
	
	public static void main(String[] args)
	{
		int choice;
		
		System.out.println("enter basket size : ");
		int bsize = sc.nextInt();
		
		Fruit[] basket = new Fruit[bsize];
		int counter = 0;
		
		while((choice = menuList()) != 0)
		{
			switch(choice)
			{
			case 1:
			{
				if(counter>=bsize)
				{	
					System.out.println("Basket is full");
					break;
				}
				basket[counter]= new Mango();
				basket[counter].setName("Mango");
				basket[counter].acceptRecord();
				counter++;
				break;
			}
			case 2:
			{
				if(counter>=bsize)
				{	
					System.out.println("Basket is full");
					break;
				}
				basket[counter]= new Orange();
				basket[counter].setName("Orange");
				basket[counter].acceptRecord();
				counter++;
				break;
			}
			case 3:
			{
				if(counter>=bsize)
				{	
					System.out.println("Basket is full");
					break;
				}
				basket[counter] = new Apple();
				basket[counter].setName("Apple");
				basket[counter].acceptRecord();
				counter++;
				break;
			}
			case 4:
			{
				for(int i=0; i<counter; i++)
				{
					System.out.println(basket[i].getName());
				}
				break;
			}
			case 5:
			{
				for(int i = 0; i<counter; i++)
				{
					System.out.println(basket[i].toString());
				}
				break;
			}
			case 6:
			{
				for(int i=0; i<counter; i++)
				{
					if(!basket[i].getIsFresh())
					{
						System.out.println(basket[i].taste());
					}
				}
				break;
			}
			case 7:
			{
				System.out.println("enter index");
				int index = sc.nextInt();
				if(index < 0 || index > counter)
					 System.out.println("Invalid Index Input");
				else
					basket[index].setIsFresh(false);
				break;
			}
			case 8:
			{
				for(int i=0; i<counter; i++)
				{
					if(basket[i].taste().equals("sour"))
					{
						basket[i].setIsFresh(false);
					}
				}
				break;
			}
			
			}
		}
		
	}
	
	
	
	

}
