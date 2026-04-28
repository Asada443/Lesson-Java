package com.example.ab5;

public class Rectangle extends Shape{
	
	int length;
	int width;
	
	Rectangle(int length,int width){
		
		this.length=length;
		this.width=width;
	}
	
	@Override
	
	void calculateArea() {
		System.out.println("面積:"+length*width);
	}
	void calculatePerimeter() {
		
		System.out.println("周囲長:"+(length+width)*2);
		
	}
	

}
