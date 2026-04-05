import java.util.Scanner;

public class Student 
{
	Scanner sc = new Scanner(System.in);
	private int id;
	private String name;
	private double marks;
	
	public Student()
	{
		
	}
	public Student(int id, String name, double marks)
	{
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	public int getId() {
		return id;
	}
	
	public void acceptRecord()
	{
		System.out.println("Enter id: ");
		this.id = sc.nextInt();
		System.out.println("enter name : ");
		this.name = sc.next();
		System.out.println("enter marks : ");
		this.marks = sc.nextDouble();
	}
	
	public void displayRecord()
	{
		System.out.println("id : "+this.id);
		System.out.println("name : "+this.name);
		System.out.println("marks : "+this.marks);	
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	@Override
	public String toString()
	{
		return String.format("id : %d, name : %s, marks : %f",id,name,marks);
	}
	

}
