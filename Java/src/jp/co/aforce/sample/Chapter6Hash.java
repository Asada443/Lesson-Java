package jp.co.aforce.sample;

/*import java.util.HashMap;*/

import java.util.HashSet;

public class Chapter6Hash {

	public static void main(String[] args) {

		/*HashMap<String, Integer> student = new HashMap<>();
		
		student.put("a", 100);
		student.put("b", 80);
		student.put("C", 60);
		
		System.out.println(student);  問１
		
		System.out.println(student.get("a"));
		*/ /*問2*/

		HashSet<String> set = new HashSet<>();

		set.add("Java");
		set.add("Python");
		set.add("Java");
		set.add("Ruby");
		set.add("Python");

		System.out.println(set);

	}

}
