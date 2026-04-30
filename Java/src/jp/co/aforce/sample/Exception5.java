package jp.co.aforce.sample;

public class Exception5 {

	public static void main(String[] args) {

		try {
			int result = 10 / 0;
			System.out.println("計算結果:" + result);
		} catch (ArithmeticException e) {
			System.out.println("0で割ることはできません" );
		}

	}

}
