package jp.co.aforce.cast;

public class Main2 {

	public static void main(String[] args) {

		Animal animal = new Dog();

		Dog dog = (Dog) animal;

		dog.bark();

	}

}
