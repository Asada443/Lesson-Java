package jp.co.aforce.Ref;

public class Q4 {
	
	public static void main(String[]args) {
		
		String name =new String("あああ");
		
		System.out.println(name.getClass().getName());
		
		
	}

}

class Animal{
	
	void speak() {
		System.out.println("鳴く!");
	}
}

class Dog extends Animal{
	
	@Override
	void speak() {
		System.out.println("ワン!");
	}
	
	
}