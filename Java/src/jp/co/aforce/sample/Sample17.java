package jp.co.aforce.sample;

import java.lang.reflect.Method;

public class Sample17 {

	public void methodA() {
	
	}
	
	public void methodB() {
	}
	
	public void methodC() {
	}
	
	
	public static void main(String[]args) {
		
		Class<?> clazz = Sample17.class;
	
		Method[] methods = clazz.getDeclaredMethods();
	
		for (Method method : methods) {
			System.out.println(method.getName());
			
		}
	}
	
	

}
