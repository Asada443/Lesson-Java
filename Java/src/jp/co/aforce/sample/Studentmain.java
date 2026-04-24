package jp.co.aforce.sample;

public class Studentmain {
	
	public static void main(String[] args) {
		
		Student student = new Student();
		
		student.name= "太郎";
		student.japanese=60;
		student.math=80;
		
		student.showResult();
		
	}

}
