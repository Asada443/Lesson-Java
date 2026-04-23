package jp.co.aforce.sample;

import java.util.Scanner;

public class Chapter7q2 {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		System.out.print("数字を入力してください：");
		int number = scanner.nextInt();
		
		if(number>=0) {
			System.out.println("正");
		}else {
			System.out.println("負");
		}
		
		scanner.close();
	}

}
