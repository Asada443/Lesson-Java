package jp.co.aforce.sample;

public class Employee {

	int id;
	String name;
	double salary;

	public Employee(int id, String name, int salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	void raiseSalary(double percent) {
		salary = salary + salary * percent / 100;
		System.out.println(name + "の昇給後の給与：" + salary);

	}
	public static void main(String[] args) {
		
		Employee employee=new Employee(1,"朝田",100);
		
		employee.raiseSalary(10);
	}

}
