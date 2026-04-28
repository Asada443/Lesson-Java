package com.example.Inter3;

import com.example.Inter2.Animal;

public class Bird implements Flyable, Animal {
	
	@Override
	
	public void makeSound() {
		System.out.println("カー");
	}
	
	public void fly() {
		System.out.println("飛ぶ");
	}

}
