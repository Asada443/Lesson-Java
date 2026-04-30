package jp.co.aforce.sample;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*import java.util.ArrayList;
import java.util.Collections;*/

/*import java.time.LocalDate;*/

public class Library {
	public static void main(String[] args) {

		/*	問1*/
		/*LocalDate now = LocalDate.now();
		LocalDate nextweek = now.plusDays(7);
		System.out.println(nextweek);*/
		
		
		/*	問２*/
		/*int num=-10;
		
		int result=Math.abs(num);
		
		System.out.println(result);*/
		
		/*ArrayList<Integer>list=new ArrayList<>();
		
		list.add(5);
		list.add(3);
		list.add(8);
		list.add(1);
		
		Collections.sort(list);
		
		System.out.println(list);
		*/
		
		LocalDateTime now=LocalDateTime.now();
		
		
		
		DateTimeFormatter formatter =
				DateTimeFormatter.ofPattern("yyyy年M月d日 H時mm分");

		System.out.println(now.format(formatter));
	}

}
