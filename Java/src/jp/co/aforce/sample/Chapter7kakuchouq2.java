package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.List;

public class Chapter7kakuchouq2 {
	
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		
		list.add(1);
		list.add(2);
		list.add(3);
		
		for(Integer number:list) {
			System.out.println(number);
		}
	}

}
