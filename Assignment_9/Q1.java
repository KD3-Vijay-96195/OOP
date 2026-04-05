import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Q1 
{
	public static Scanner sc = new Scanner(System.in);
	public static void getInstance()
	{
		
		List<Student> list = new ArrayList<>();
		Collections.addAll(list, 
				new Student(1, "Akram", 15.5),
				new Student(2, "Prajwal", 45.6),
				new Student(3, "Rahil", 49.6),
				new Student(4, "suraj", 44.5)
				);
	}
	
	public static int menuList()
	{
		System.out.println("0. Exit");
		System.out.println("1. add student");
		System.out.println("2. display Students");
		System.out.println("3. search student");
		System.out.println("4. sort students on roll");
		System.out.println("5. sort students on name");
		System.out.println("6. sort students on marks");
		System.out.println("enter your choice");
		int choice = sc.nextInt();
		return  choice;
	}
	
	public static void main(String[] args) 
	{
		List<Student> list = new ArrayList<>();
		
		int choice;
		while((choice = menuList()) != 0)
		{
			switch(choice)
			{
			case 1:
			{
				Student s = new Student();
				s.acceptRecord();
				list.add(s);
				break;
			}
			case 2:
			{
				Iterator<Student> it = list.iterator();
				while(it.hasNext())
				{
					it.next().displayRecord();
				}
				break;
			}
			case 3:
			{
				System.out.println("Enter student id : ");
				int idx = sc.nextInt();
				
				for(int i=0; i<list.size(); i++)
				{
					if(list.get(i).getId() == idx)
					{
						list.get(i).displayRecord();
					}
					else
					{
						System.out.println("Record Not Found");
					}
				}
				break;
			}
			case 4:
			{
				list.sort((x,y)->x.getId()-y.getId());
				System.out.println(list);
				break;
			}
			case 5:
			{
				list.sort((x,y)->x.getName().compareTo(y.getName()));
				System.out.println(list);
				break;
			}
			case 6:
			{
				list.sort((x,y)-> (int) (x.getMarks()-y.getMarks()));
				System.out.println(list);
				break;
			}
			}
		}
		
		
	}

}









































