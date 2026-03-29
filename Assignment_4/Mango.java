package Q1.com.app.fruits;

public class Mango extends Fruit
{
	public Mango()
	{
		
	}
	public Mango(String name, String color, double weight, boolean isfresh)
	{
		super(name, color, weight, isfresh);
		
	}
	
	public void acceptRecord()
	{
		super.acceptRecord();
	}
	
	@Override
	public String taste()
	{
		return "Sweet";
	}

}
