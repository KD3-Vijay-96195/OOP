import java.util.Scanner;

public class Q1
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter an integer : ");
		int i = sc.nextInt();
		
		System.out.println("given number : "+i);
		
		String str = Integer.toBinaryString(i);
		System.out.println("Binary Equivalent : "+str);
		
		str = Integer.toOctalString(i);
		System.out.println("Octal Equivalent : "+str);
		
		str = Integer.toHexString(i);
		System.out.println("HexaDecimal Equivalent : "+str);
			
	}

}
