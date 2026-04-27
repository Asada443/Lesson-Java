package jp.co.aforce.practice;

public class PracticeTest2 {

	public static void main(String[] args) {
		double TAX = 0.1;
		System.out.println("問題1 " + TAX);

		int x = 480;
		double price = (x * TAX + x);

		System.out.println("問題2 " + price);

		String name = "朝田 陸仁";

		System.out.println("問題3 " + name);

		String item = "この商品の値段は";
		String yen = "円です";

		System.out.println("問題4 " + item + price + yen);

	}

}
