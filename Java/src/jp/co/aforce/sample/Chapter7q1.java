package jp.co.aforce.sample;

import java.util.Scanner;

public class Chapter7q1 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("数字を入力してください：");
		int number = scanner.nextInt();

		if (number % 2 == 0) {
			System.out.println("偶数");
		} else {
			System.out.println("奇数");

		}

		scanner.close();

	}

}
