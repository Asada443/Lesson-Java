package jp.co.aforce.c10Overload;

public class Rectangle {
	
	 int width;
	    int height;

	    Rectangle(int width, int height) {
	        this.width = width;
	        this.height = height;
	    }

	    Rectangle(int width) {
	        this.width = width;
	        this.height = width;
	    }


}
