package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q3 
{
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<Integer>();
		
		Collections.addAll(list,1,2,3,4,5,6,7,8,9);
		
		System.out.println("list : "+list);
		
		list.set(2, 5);
		System.out.println(list);
		
	}

}
