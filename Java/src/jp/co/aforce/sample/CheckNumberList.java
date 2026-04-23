package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.List;

public class CheckNumberList {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();

		int number = 9996;

		if (number >= 10) {
			list.add("large");
		} else {
			list.add("small");
		}

		System.out.println(list);
	}

}
