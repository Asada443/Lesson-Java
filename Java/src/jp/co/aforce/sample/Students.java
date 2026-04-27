package jp.co.aforce.sample;

public class Students {
	
	String name;
	int[] scores;
	
	public Students(String name, int[]scores) {
		this.name=name;
		this.scores=scores;
	}
	
	void showAverage() {
		
		int total = 0;
		
		for(int i = 0;  i<scores.length; i++) {
			total+= scores[i];
			
		}
		
		double average = (double)total/scores.length;
		
		System.out.println(name+"の平均点"+average);
	}
	
	public static void main(String[] args) {
		
		Students student = new Students("朝田", new int[]{80,90,70});
			
		student.showAverage();
	}

}
