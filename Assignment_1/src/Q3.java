import java.util.Scanner;

class FoodMenu
{
	private String name;
	private double price;
	
	public FoodMenu(String name, double price)
	{
		this.name = name;
		this.price = price;
	}
	
	public double getPrice()
	{
		return this.price;
	}
	
	public static int menuList()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("0. Exit");
		System.out.println("1. Dosa");
		System.out.println("2. Samosa");
		System.out.println("3. Idli");
		System.out.println("4. Generate Bill");
		
		System.out.println("enter your choice : ");
		
		int choice = sc.nextInt();
		return choice;
	}
}

public class Q3 
{
	public static void main(String[] args)
	{
		int choice = -1 ;
		double sum = 0;
		FoodMenu fm1 = new FoodMenu("Dosa", 100);
		FoodMenu fm2 = new FoodMenu("Samosa", 20);
		FoodMenu fm3 = new FoodMenu("idli", 30);

		
		while((choice = FoodMenu.menuList()) != 0)
		{
			
			switch(choice)
			{
			case 1:
			{
				sum = sum + fm1.getPrice();
				break;
			}
			case 2:
			{
				sum = sum+fm2.getPrice();
				break;
			}
			case 3:
			{
				sum = sum+fm3.getPrice();
				break;
			}
			case 4:
			{
				System.out.println("Total bill = "+sum);
				break;
			}
			}
		}
		
	}

}
