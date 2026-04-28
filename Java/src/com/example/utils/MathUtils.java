package com.example.utils;

public class MathUtils {
	
	int add(int a,int b) {
		return a+b;
	}
	public static void main(String[]args) {
		MathUtils m= new MathUtils();
		
		int result =m.add(3,5);
		
		System.out.println(result);
		
	}
	
	
}
