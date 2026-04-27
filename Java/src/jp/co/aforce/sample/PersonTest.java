package jp.co.aforce.sample;

public class PersonTest {
	 
		
	  String name;
	  int age;
	  
	  PersonTest(String name, int age){
		  this.name =name;
		  this.age =age;
	  }
	  
	  void  displayInfo() {
			System.out.println("名前：" + name);
			System.out.println("年齢：" + age + "歳");
		}
	  
		
	  public static void main(String []args) {
		  PersonTest person =new PersonTest("朝田",22);

			person.displayInfo();
			
		}
		
		
	}


