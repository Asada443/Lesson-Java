package jp.co.aforce.sample;

import java.util.Scanner;

public class Chapter7q3 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("1辺目の長さを入力してください：");
		int a = scanner.nextInt();

		System.out.print("2辺目の長さを入力してください：");
		int b = scanner.nextInt();

		System.out.print("3辺目の長さを入力してください：");
		int c = scanner.nextInt();

		if (a > b + c) {
			System.out.println("有効");
		} else if (b > a + c) {
			System.out.println("有効");
		} else if (c > a + b) {
			System.out.println("有効");
		} else {
			System.out.println("有効ではありません");
		}

		scanner.close();
	}

}
