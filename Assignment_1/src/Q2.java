import java.util.Scanner;

public class Q2 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		double num1 = 0;
		double num2 = 0;
		
		System.out.println("Enter two numbers of type double : ");
		
		if(!sc.hasNextInt())
		{
			if(sc.hasNextDouble())
			{
				 num1 = sc.nextDouble();
				 num2 = sc.nextDouble();
			}
		}
		else
		{
			System.out.println("Invalid input type");
		}
		
		System.out.println("num1 : "+num1+"   num2 :"+num2);
		double avg = (num1+num2)/2;
		
		System.out.println("avg : "+avg);
		
		
		
	}

}
