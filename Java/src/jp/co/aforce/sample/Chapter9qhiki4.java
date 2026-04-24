package jp.co.aforce.sample;

public class Chapter9qhiki4 {

	public static String repeat(String word, int times) {

		// wordをtimes回繰り返した文字列を返す

		String result = "";

		for (int i = 0; i < times; i++) {
			result += word;
		}

		return result;
	}

	public static void main(String[] args) {

		
		System.out.println(repeat("Java", 3));
	}
}
