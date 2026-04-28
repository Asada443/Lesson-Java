package jp.co.aforce.sample;

public class Books {

	String title;
	String author;
	int price;

	Books(String title, String author) {
		this.title = title;
		this.author = author;
		this.price = 100;

	}

	Books(String title, String author, int price) {
		this.title = title;
		this.author = author;
		this.price = price;

	}

	void showInfo() {
		System.out.println("タイトルは" + title);
		System.out.println("著者は" + author);
		System.out.println("価格は" + price);

	}

	public static void main(String[] args) {
		Books book1 = new Books("あああ", "佐藤");
		Books book2 = new Books("冒険", "太郎", 2000);

		book1.showInfo();
		System.out.println("------");
		book2.showInfo();

	}

}
