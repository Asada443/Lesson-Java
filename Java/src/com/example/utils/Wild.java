package com.example.utils;

/*import java.util.*;*/

public class Wild {
	
	public static void main(String[]args) {
		
		List<Integer>list=new ArrayList<>();
		
		Random random=new Random();
		
		for(int i=1; i<=10;i++) {
			int num=random.nextInt(100);
			
			list.add(num);
		}
		
		System.out.println(list);
		
	}

}
