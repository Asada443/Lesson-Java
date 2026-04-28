package com.example.Inter7;

public class Circle implements Shape {

	double radius;

	public Circle(double radius) {
		this.radius = radius;

	}

	@Override

	public double calculateArea() {
		return radius * radius * 3.14159;
	}

}
