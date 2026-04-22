package jp.co.aforce.sample;

import java.util.LinkedList;

public class Chapter6List {

	public static void main(String[] args) {

		//		List<Integer> list = new ArrayList<>();
		//
		//		list.add(1);
		//		list.add(2);
		//		list.add(3);
		//
		//		int number = 1;
		//
		//		if (list.contains(number)) {
		//			System.out.println(number + "はリストにあります");
		//		} else {
		//			System.out.println(number + "はリスト外");
		//
		//		}
		//	}

		//q2	

		/*List<String> list = new ArrayList<>();
		
			list.add("a");
			list.add("b");
			list.add("c");	
		
			 Collections.sort(list);
			 
			 System.out.println(list);*/

		/*q3*/

		LinkedList<String> list = new LinkedList<>();

		list.add("a");
		list.add("b");
		list.add("c");

		System.out.println(list.getFirst());
		System.out.println(list.getLast());

	}

}
