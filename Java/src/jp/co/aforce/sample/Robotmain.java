package jp.co.aforce.sample;

public class Robotmain {
	
	public static void main(String[] args) {
		
		Robot robot1 = new Robot();
		Robot robot2 = new Robot();
		Robot robot3 = new Robot();
		
		robot1.move("走る");
		robot2.move("飛ぶ");
		robot3.move("帰る");
	}

}
