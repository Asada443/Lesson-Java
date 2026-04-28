package jp.co.aforce.sample;

public class Persons {

	String name;
	int age;

	Persons(String name, int age) {
		this.name = name;
		this.age = age;
	}

	void showName() {
		System.out.println("名前は"+name + "です");
	}
	void showAge() {
		System.out.println("年齢は"+age+"歳です");
	}

	public static void main(String[]args) {
		Persons person = new Persons("朝田",120);
		person.showName();
		person.showAge();
	
	}

}
