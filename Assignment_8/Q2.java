package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q2 
{
	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		
		list.add("red");
		list.add("green");
		list.add("blue");
		list.add("yellow");
		list.add("purple");
		
		list.sort(null);
		
		System.err.println(list);
	}

}
