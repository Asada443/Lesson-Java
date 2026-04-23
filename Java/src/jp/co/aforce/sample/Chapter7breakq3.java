package jp.co.aforce.sample;

public class Chapter7breakq3 {

	public static void main(String[] args) {

		int[][] numbers = {
				{ 1, 2, 3 },
				{ 4, 5, 6 },
				{ 7, 8, 9 },
		};

		boolean found = false;

		for (int i = 0; i < numbers.length; i++) {
			for (int j = 0; j < numbers[i].length; j++) {
				System.out.println(numbers[i][j]);
				if (numbers[i][j] == 5) {
					System.out.println("5を見つけたので終了します");
					found = true;
					break;
				}

			}
			if (found) {
				break;
			}
		}

	}

}
