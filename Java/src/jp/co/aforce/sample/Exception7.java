package jp.co.aforce.sample;

import java.util.Scanner;

public class Exception7 {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.print("数値を入力してください: ");
		
		try {
			
			String input=sc.nextLine();
			
			int num=Integer.parseInt(input);
			
			int result =10/num;
			
			System.out.println("結果"+result);
			
		}catch(NumberFormatException e) {
			System.out.println("整数を入力してください");
		}catch(ArithmeticException e) {
			System.out.println("0では割れません");
		}
		
		
		sc.close();
		
		
		
	}

}
