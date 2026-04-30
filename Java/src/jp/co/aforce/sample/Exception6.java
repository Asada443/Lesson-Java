package jp.co.aforce.sample;

public class Exception6 {

	public static void main(String[] args) {

		try {
			int[] list = { 1, 2, 3 };
			System.out.println(list[4]);

		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("配列の範囲外です");
		}

	}

}
