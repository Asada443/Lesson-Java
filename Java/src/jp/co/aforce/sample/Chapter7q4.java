package jp.co.aforce.sample;

import java.util.Scanner;

public class Chapter7q4 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("数字を入力してください：");
		int number = scanner.nextInt();

		if (number <= 12) {
			System.out.println("無料");
		} else if (number >= 13 && number <= 59) {
			System.out.println("1000円");
		} else if (number >= 60) {
			System.out.println("500円");
		}
		
		scanner.close();

	}

}
