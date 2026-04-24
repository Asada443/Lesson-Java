package jp.co.aforce.sample;

public class Carmain {
	
	public static void main(String[] args) {
		
		Car car1= new Car();
		Car car2 = new Car();
		
		car1.name=("軽自動車");
		car2.name=("スポーツカー");
		
		car1.speed=20;
		car2.speed=300;
		
		car1.showName();
		car1.showSpeed();
		car2.showName();
		car2.showSpeed();
		
	}

}
