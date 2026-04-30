package jp.co.aforce.cast;

public class Main3 {
	
	 public static void main(String[] args) {

	        Shape s1 = new Circle();
	        Shape s2 = new Rectangle();
	        
	        if (s1 instanceof Circle) {
	            Circle c = (Circle) s1;
	            c.radius();
	        }

	        if (s2 instanceof Rectangle) {
	            Rectangle r = (Rectangle) s2;
	            r.area();
	        }
	        
	 }

}
