package jp.co.aforce.sample;

public class Chapter6HairetuList {

	public static void main(String[] args) {

		/*Integer[] numbers = { 1, 2, 3, 4, 5 };
		
		List<Integer> list = new ArrayList<>(Arrays.asList(numbers));
		
		System.out.println(list);
		*/
		/*
		List<String> list = new ArrayList<>();
		
		list.add("a");
		list.add("b");
		list.add("c");
		
		String[] array = list.toArray(new String[0]);
		
		System.out.println(Arrays.toString(array));*/

		String[] names = {"田中", "佐藤", "鈴木"};
		
		int[] scores = {80, 90, 70};
		
		int sum = 0;
		
		for (int i = 0; i < scores.length; i++) {
			sum += scores[i];
		}
		
		double average = (double) sum / scores.length;
		
		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i] + " : " + scores[i] + "点");
		}
		
		System.out.println("平均点：" + average);
		
		
	}

}
