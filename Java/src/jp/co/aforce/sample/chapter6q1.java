
package jp.co.aforce.sample;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*q1*/

/*import java.util.ArrayList;
import java.util.List;

public class chapter6q1 {
	
	public static void main(String[] args) {
	
	List<Integer> list = new ArrayList<>();
	
	list.add (1);
	list.add (2);
	list.add (3);
	list.add (4);
	
	for (int i = list.size() - 1; i >= 0; i--) {
        System.out.println(list.get(i));
    }
	
	
}
}*/

public class chapter6q1 {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();

		list.add(1);
		list.add(2);
		list.add(2);
		list.add(3);
		list.add(4);

		Set<Integer> set = new HashSet<>(list);

		System.out.println(set);

	}

}
