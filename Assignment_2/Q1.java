import java.util.Scanner;

class Invoice 
{
	
	private String partNo;
	private String partDesc;
	private int Qty;
	private double price;
	
	public Invoice()
	{
		this.partNo = null;
		this.partDesc = null;
		this.Qty = 0;
		this.price = 0.0;
	}
	
	public String getPartNo()
	{
		return this.partNo;
	}
	
	public void setPartNo(String partNo)
	{
		this.partNo = partNo;
	}
	
	public String getPartDesc()
	{
		return this.partDesc;
	}
	
	public void setPartDesc(String partDesc)
	{
		this.partDesc = partDesc;
	}
	
	public int getQty()
	{
		return this.Qty;
	}
	
	public void setQty(int Qty)
	{
		if(Qty <0)
		{
			this.Qty = 0;
		}
		else
		{
			this.Qty = Qty;
		}
	}
	
	public double getPrice()
	{
		return this.price;
	}
	
	public void setPrice(double Price)
	{
		if(price < 0)
		{
			this.price = 0.0;
		}
		else
		{
			this.price = price;
		}
		
	}
}

class InvoiceRecord
{
	Invoice inv = new Invoice();
	
	public void acceptRecord()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("partNo : ");
		String partNo = sc.next();
		inv.setPartNo(partNo);
		
		System.out.println("partDesc : ");
		String partDesc = sc.next();
		inv.setPartDesc(partDesc);
		
		System.out.println("Qty : ");
		int Qty = sc.nextInt();
		inv.setQty(Qty);
		
		System.out.println("price : ");
		double price = sc.nextDouble();
	    inv.setPrice(price);
	}
	
	public void printRecord()
	{
		System.out.println("partNo : "+inv.getPartNo());
		System.out.println("partDesc : "+inv.getPartDesc());
		System.out.println("Qty : "+inv.getQty());
		System.out.println("price : "+inv.getPrice());
	}

}

public class Q1
{
	
	
public static void main(String[] args)
{
	InvoiceRecord itest = new InvoiceRecord();
	
	itest.acceptRecord();
	itest.printRecord();
}
}
