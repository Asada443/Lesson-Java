package jp.co.aforce.c10Overload;

public class Main2 {
	
	 static int sum(int... nums) {

	        int total = 0;

	        for (int num : nums) {
	            total += num;
	        }

	        return total;
	    }

	    public static void main(String[] args) {

	        System.out.println(sum(1, 2));
	        System.out.println(sum(1, 2, 3));
	        System.out.println(sum(10, 20, 30, 40));

	    }

}
