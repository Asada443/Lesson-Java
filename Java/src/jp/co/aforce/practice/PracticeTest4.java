package jp.co.aforce.practice;

import java.util.ArrayList;
import java.util.List;

public class PracticeTest4 {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();

		list.add("犬");
		list.add("猫");
		list.add("うさぎ");
		list.add("へび");
		String target = "犬";

		if (list.contains(target)) {
			System.out.println(target + "はリストに含まれています");
		} else {
			System.out.println(target + "はリストに含まれていません");
		}

		int month = 4; /*問題の指定は無視してしまいました*/
		switch (month) {

		case 1:
			System.out.println("冬物セール");
			break;
		case 2:
			System.out.println("春物を売る");
			break;
		case 3:
			System.out.println("春物を売る");
			break;
		case 4:
			System.out.println("春物を売る");
			break;
		case 5:
			System.out.println("春物セール");
			break;
		case 6:
			System.out.println("夏物を売る");
			break;
		case 7:
			System.out.println("夏物を売る");
			break;
		case 8:
			System.out.println("夏物セール");
			break;
		case 9:
			System.out.println("秋物を売る");
			break;
		case 10:
			System.out.println("冬物を売る");
			break;
		case 11:
			System.out.println("冬物を売る");
			break;
		case 12:
			System.out.println("冬物を売る");
			break;
		default:
			System.out.println("不正な月です。");
		}
	}
}
