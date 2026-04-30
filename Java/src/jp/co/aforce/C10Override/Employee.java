package jp.co.aforce.C10Override;

public class Employee {

	int id;

	Employee(int id) {
		this.id = id;
	}

	@Override
	public boolean equals(Object obj) {
		
		if(this==obj) {
			return true;
		}else {
			return false;
			}
		
		
		
	}

}
