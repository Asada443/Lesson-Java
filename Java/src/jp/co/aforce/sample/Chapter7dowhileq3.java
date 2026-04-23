package jp.co.aforce.sample;

import java.util.Scanner;

public class Chapter7dowhileq3 {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int sum=0;
		int number=-1;
		
		do {System.out.print("数字を入力してください : ");
		number = scanner.nextInt();
		sum+= number;
		}while(number !=0);
		
		System.out.println(sum);
		
		scanner.close();
	}

}
