package jp.co.aforce.practice;

public class PracticeTest5 {
	public static void main(String[] args) {

	int fortune = new java.util.Random().nextInt(4);

	switch(fortune)
	{
	
	case 1:System.out.println("吉です");
	break;
	case 2:System.out.println("中吉です");
	break;
	case 3:System.out.println("大吉です");
	break;
	default:System.out.println("凶です");
	break;
	}
	}
}
