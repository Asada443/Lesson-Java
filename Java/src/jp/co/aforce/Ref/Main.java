package jp.co.aforce.Ref;

public class Main {

	public static void main(String[] args) {

		Class<MyClass> clazz = MyClass.class;

		if (clazz.isAnnotationPresent(MyAnnotation.class)) {

			MyAnnotation annotation = clazz.getAnnotation(MyAnnotation.class);

			System.out.println(annotation.value());

		}

	}
}
