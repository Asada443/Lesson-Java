package jp.co.aforce.sample;

import java.util.Scanner;

public class Chapter7switchq3 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("1～7までの番号を入力してください：");
		int number = scanner.nextInt();

		switch (number) {
		case 1:
			System.out.println("月曜日");
			break;
		case 2:
			System.out.println("火曜日");
			break;
		case 3:
			System.out.println("水曜日");
			break;
		case 4:
			System.out.println("木曜日");
			break;
		case 5:
			System.out.println("金曜日");
			break;
		case 6:
			System.out.println("土曜日");
			break;
		case 7:
			System.out.println("日曜日");
			break;
		default:
			System.out.println("1～7までの番号を入力してください。");

		}
		
		scanner.close();

	}

}
