package jp.co.aforce.sample;

public class Student {
	
	String name;
	int japanese;
	int math;
	
	
	int getTotal() {
		return japanese+ math;
		
	}
	
	double getAverage(){
		return getTotal()/2.0;
	}
	
	void showResult() {
		System.out.println("名前"+name);
		System.out.println("合計"+getTotal());
		System.out.println("平均"+getAverage());
	}
}
