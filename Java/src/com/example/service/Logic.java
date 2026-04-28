package com.example.service;

import com.example.model.Student;

public class Logic {

	public void judge(Student student) {

		if (student.score >= 60) {
			System.out.println(student.name + "さんは合格です。");
		} else {
			System.out.println(student.name + "さんは不合格です。");
		}

	}

}
