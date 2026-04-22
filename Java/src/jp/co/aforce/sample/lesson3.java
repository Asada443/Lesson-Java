package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.List;

public class lesson3 {

	public static void main(String[] args) {

		List<Integer> numberList = new ArrayList<>();

		numberList.add(1);
		numberList.add(2);
		numberList.add(3);
		numberList.add(4);
		numberList.add(5);
		numberList.add(6);

		numberList.clear();

		System.out.println(numberList);
	}

}
