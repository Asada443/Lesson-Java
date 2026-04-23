package jp.co.aforce.sample;

import java.util.Scanner;

public class Chapter7switchq5 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("A～Fまでのアルファベットを入力してください：");
		String grade = scanner.nextLine();

		switch (grade) {
		case "A":
			System.out.println("すごい");
			break;
		case "B":
			System.out.println("まあまあ");
			break;
		case "C":
			System.out.println("ふつう");
			break;
		case "D":
			System.out.println("もっとがんばりましょう");
			break;
		case "E":
			System.out.println("かなりひどい");
			break;
		case "F":
			System.out.println("退学");
			break;
		default:
			System.out.println("A～Fを入力してください");

		}
		scanner.close();
	}

}
