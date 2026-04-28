package jp.co.aforce.sample;

public class Cars {

	String name;
	int speed;

	Cars() {
		this.name = "未設定";
		this.speed = 0;
	}

	Cars(String name, int speed) {
		this.name = name;
		this.speed = speed;
	}

	void showInfo() {
		System.out.println("名前:" + name);
		System.out.println("スピード:" + speed);
	}

	public static void main(String[] args) {

		Cars car1 = new Cars();
		car1.showInfo();

		System.out.println("------------");

		Cars car2 = new Cars("朝田", 120);

		car2.showInfo();

	}

}
