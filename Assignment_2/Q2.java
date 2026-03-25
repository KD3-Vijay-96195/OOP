import java.util.Scanner;

class Employee
{
	private String firstName;
	private String lastName;
	private double monthlySal;
	
	public Employee()
	{
		this.firstName = null;
		this.lastName = null;
		this.monthlySal = 0.0;
	}
	
	public String getFirstName()
	{
		return this.firstName;
	}
	
	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}
	
	public String getLastName()
	{
		return this.lastName;
	}
	
	public void setLatName(String lastName)
	{
		this.lastName = lastName;
	}
	
	public double getMonthlySal()
	{
		return this.monthlySal;
	}
	
	public void setMonthlySal(double monthlySal)
	{
		if(monthlySal < 0.0)
		{
			System.out.println("negative salary not allowed");
			return;
			
		}
		this.monthlySal = monthlySal;
	}
	
	public double getYearlySal()
	{
		return this.monthlySal*12;
	}
	
	public double getHikedSal()
	{
		return this.monthlySal*12*1.1;  //10% hike
	}
}

class EmployeeRecord
{
	Employee emp = new Employee();
	
	public void acceptRecord()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter first name : ");
		String firstname = sc.next();
		emp.setFirstName(firstname);
		
		System.out.println("enter last name : ");
		String lastname = sc.next();
		emp.setLatName(lastname);
		
		System.out.println("enter monthly salary : ");
		double monthlySal = sc.nextDouble();
		emp.setMonthlySal(monthlySal);
	}
	
	public void printRecord()
	{
		System.out.println("first name : "+emp.getFirstName());
		System.out.println("last name : "+emp.getLastName());
		System.out.println("monthly salary : "+emp.getMonthlySal());
	}
}
public class Q2 
{
	public static void main(String[] args)
	{
		Employee emp1 = new Employee();
		Employee emp2 = new Employee();
		
		emp1.setMonthlySal(1000);
		System.out.println("emp1 yearly sal = "+emp1.getYearlySal());
		
		emp2.setMonthlySal(2000);
		System.out.println("emp2 yearly sal = "+emp2.getYearlySal());
		
		
		System.out.println("emp1 hiked yearly sal = "+emp1.getHikedSal());
		System.out.println("emp2 hiked yearly sal = "+emp2.getHikedSal());
		
		
		
	}

}
