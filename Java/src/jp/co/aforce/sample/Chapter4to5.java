package jp.co.aforce.sample;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Chapter4to5 {
	
	 public static void main(String[] args) {
			/*String str1 = "Java";
			String str2 = "Programming";
			 String str3 = str1.substring(1, 3) + str2.substring(2, 5);
			 System.out.println(str3);*/ /*問１*/
		 
		 LocalDate today = LocalDate.now();
		 LocalDate birthday = LocalDate.of(2026, 10, 22);
		 
		 
		 long days = ChronoUnit.DAYS.between(today, birthday);

	        System.out.println("誕生日まであと " + days + " 日です");
		 
	 }

}
