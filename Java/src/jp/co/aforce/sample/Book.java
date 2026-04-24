package jp.co.aforce.sample;

public class Book {

	String title;
	String author;
	int price;

	public Book(String title, String author, int price) {
		this.title = title;
		this.author = author;
		this.price = price;
	}

	void showInfo() {
		System.out.println("タイトル：" + title);
		System.out.println("著者：" + author);
		System.out.println("価格：" + price + "円");
	}
	
	public static void main(String[] args) {

        Book book = new Book("Java入門", "山田太郎", 2000);

        book.showInfo();
    }

}
