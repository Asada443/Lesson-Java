package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Chapter6HairetuList {

	public static void main(String[] args) {

		Integer[] numbers = { 1, 2, 3, 4, 5 };

		List<Integer> list = new ArrayList<>(Arrays.asList(numbers));

		System.out.println(list);

	}

}
