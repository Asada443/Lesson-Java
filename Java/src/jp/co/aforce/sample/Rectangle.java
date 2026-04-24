package jp.co.aforce.sample;

public class Rectangle {

	int width;
	int height;
	
	 public Rectangle(int width, int height) {
	        this.width = width;
	        this.height = height;
	    }

	void showArea() {
		int area = width * height;
		System.out.println("面積：" + area);
	}

}
