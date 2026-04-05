package com.sunbeam;


enum TrafficLight
{
	RED(30), 
	GREEN(60), 
	YELLOW(10);
	
	private int duration;
	
	TrafficLight(int duration)
	{
		this.duration = duration;
	}
	
	public int getDuration()
	{
		return this.duration;
	}
	
}

public class Q4 
{
	public static void main(String[] args)
	{
		for(TrafficLight light : TrafficLight.values())
		{
			System.out.println(light + "->"+light.getDuration()+"seconds");
		}
	}

}
