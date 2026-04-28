package com.example.app;
import com.example.model.Student;
import com.example.service.Logic;

public class Main3 {
	
	public static void main(String[]args) {
		
		Student student =new Student("太郎",100);
		Logic logic =new Logic();
		
		logic.judge(student);
		
		
	}
	
	

}
