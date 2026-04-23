package jp.co.aforce.sample;

public class Chapter7breakq2 {
	
	public static void main(String[] args) {
		
		int[]numbers = {1,2,3,4,5,6,7,8,9,10};
		
		for(int number:numbers) {
			if(number==7) {
				break;
			}
			System.out.println(number);
		}
		
	}

}
