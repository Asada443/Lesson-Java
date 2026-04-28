package com.example.ab4;

public class Student extends Person{
	
	Student(String name){
		
		super(name);
		
	}
	
	@Override
	
	void introduce() {
		System.out.println("私は"+name+"です");
	}
	
	

}
