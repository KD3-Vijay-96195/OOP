
// String Reverse

import java.util.Scanner;


public class Q1 
{
	public static String strRev(String str)
	{
		char[]ch = str.toCharArray();
		int i =0;
		int j = ch.length-1;
		
		while(i<j)
		{
			char temp = ch[i];
			ch[i] = ch[j];
			ch[j] = temp;
			
			i++;
			j--;
		}
		
		String s = new String(ch);
		
		return s;
	}
	
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String : ");
		String str = sc.next();
		System.out.println();
		
		System.out.println("Reverse : "+strRev(str));
		
		
	}
	

}
