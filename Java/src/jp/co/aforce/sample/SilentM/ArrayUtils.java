package jp.co.aforce.sample.SilentM;

public class ArrayUtils {
	
	public static int[]list = {1,2,3,4};
	
	  public static int max() {

	        int max = list[0];

	        for (int i = 1; i < list.length; i++) {
	            if (list[i] > max) {
	                max = list[i];
	            }
	        }

	        return max;
	    }

}
