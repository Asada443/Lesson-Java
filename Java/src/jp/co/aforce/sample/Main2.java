package jp.co.aforce.sample;

public class Main2 {
	public static void main(String[] args) {

		player p1 = new player();

		player p2 = new player();

		System.out.println("初期状態:");
		System.out.println("p1.hp =" + p1.hp1);
		System.out.println("p2.hp=" + p2.hp2);

		p1.hp1 -= 30;

		System.out.println("\nダメージ後:");
		System.out.println("p1,hp=" + p1.hp1);
		System.out.println("p2.hp=" + p2.hp2);
	}


}
