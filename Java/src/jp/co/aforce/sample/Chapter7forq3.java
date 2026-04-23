package jp.co.aforce.sample;

public class Chapter7forq3 {
	
	public static void main(String[] args) {
		
		int a =1;
		int b=1;
		
		for(int i=1; i<=10;i++) {
			
			System.out.println(a);
			
			int next =a+b;
			
			a=b;
			b=next;
		}
	}

}
