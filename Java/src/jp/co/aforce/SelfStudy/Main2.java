package jp.co.aforce.SelfStudy;

public class Main2 {
	
	 public static void main(String[] args) {
		 
		 Class<SampleClass>clazz=SampleClass.class;
		 
		 if(clazz.isAnnotationPresent(MyAnnotation.class)) {
			 System.out.println("付いてる");
		 }else {
			 System.out.println("付いていない");
		 }
		 
		 
	 }

}
