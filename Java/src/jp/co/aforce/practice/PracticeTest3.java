package jp.co.aforce.practice;

import java.util.ArrayList;
import java.util.List;

public class PracticeTest3 {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();

		list.add("シャープペンシル");
		list.add("ボールペン");
		list.add("リングノート");
		list.add("クリップ");
		list.add("消しゴム");

		String element1 = list.get(1);

		System.out.println("問題2 " + element1);

		/* 問題３.4.5*/
		List<String> nameList = new ArrayList<>();

		nameList.add("山田太郎");
		nameList.add("鈴木花子");
		nameList.add("佐藤二郎");
		nameList.add("山田太郎");
		nameList.add("高橋三郎");

		String elementName = nameList.get(2);

		System.out.println("問題5 " + elementName);

		ArrayList<Integer> list1 = new ArrayList<>();

		list1.add(10);
		list1.add(15);
		list1.add(16);
		list1.add(19);

		ArrayList<Integer> list2 = new ArrayList<>();
		list2.add(11);
		list2.add(12);
		list2.add(18);
		list2.add(20);

		ArrayList<Integer> allList = new ArrayList<>();

		allList.addAll(list1);
		allList.addAll(list2);

		/*問題6*//*for(int num:allList) {
				System.out.println(num);
				}*/

		ArrayList<Integer> list3 = new ArrayList<>();
		list3.add(13);
		list3.add(14);
		list3.add(17);
		list3.add(21);

		for (int num : allList) {
			System.out.println(num);
		}

		for (int nums : list3) {
			System.out.println(nums);
		}
	}

}
