package com.example.Inter4;

public class Circle implements MathConstants {



	double radius;
	
	public Circle(double radius) {
		this.radius=radius;
	}
	
	public double area() {
		
		return radius*radius*PI;
	}
	
	

}
