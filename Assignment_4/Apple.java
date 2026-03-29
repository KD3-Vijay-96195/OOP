package Q1.com.app.fruits;

public class Apple extends Fruit 
{
	public Apple()
	{
		
	}
	public Apple(String name, String color, double weight, boolean isfresh)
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
		return "sweet and sour";
	}
	
	
	

}
