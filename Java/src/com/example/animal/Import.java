package com.example.animal;
import java.util.ArrayList;
import java.util.List;

public class Import {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();

		list.add("あ");
		list.add("い");
		list.add("う");
		
		for(String s:list) {
			System.out.println(s);
		}

	}
}
