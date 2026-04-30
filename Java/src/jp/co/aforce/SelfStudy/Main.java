package jp.co.aforce.SelfStudy;

import java.lang.reflect.Method;

public class Main {
	
	public static void main(String[]args) {
		
		Class<?>clazz =Person.class;
		
		Method[]methods=clazz.getDeclaredMethods();
		
		for(Method method :methods) {
			System.out.println(method.getName());
		}
		
	}

}
