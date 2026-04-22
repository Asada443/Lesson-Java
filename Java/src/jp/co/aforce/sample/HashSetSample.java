package jp.co.aforce.sample;

import java.util.HashMap;
import java.util.Map;

public class HashSetSample {

	public static void main(String[] args) {

		/*Set<Integer> numList = new HashSet<Integer>();
		
		numList.add(2);
		numList.add(1);
		numList.add(1);
		numList.add(3);
		
		System.out.println(numList);*/

		Map<String, Integer> nameMap = new HashMap<>();

		nameMap.put("Bob", 1);
		nameMap.put("Alice", 2);
		nameMap.put("John", 2);
		nameMap.put("Tom", 1);
		
		/*int value = nameMap.get("Alice");*/
		
		nameMap.remove("Alice");
		
		
		System.out.println(nameMap);

	}

}
