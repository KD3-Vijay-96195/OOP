package Q1.com.app.fruits;

public class Orange extends Fruit
{
	public Orange()
	{
		
	}
	public Orange(String name, String color, double weight, boolean isfresh)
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
		return "sour";
	}

}

