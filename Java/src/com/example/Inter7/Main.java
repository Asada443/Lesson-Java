package com.example.Inter7;

public class Main {
	
	public static void main(String[]args) {
		
		Shape circle =new Circle(5);
		Shape rectangle =new Rectangle(2,3);
		
		System.out.println("円の面積は、"+circle.calculateArea());
		System.out.println("長方形の面積は、"+rectangle.calculateArea());

	}

}
