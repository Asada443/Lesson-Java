package com.example.Inter5;

public interface Printer {

	public abstract void print();

	public  default void showStatus() {
		System.out.println("良い状態です");
	}

}
