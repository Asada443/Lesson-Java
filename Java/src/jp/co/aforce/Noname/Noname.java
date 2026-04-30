package jp.co.aforce.Noname;

public class Noname {

	public static void main(String[] args) {
		   
		   Runnable runnable =new Runnable(){
		   
		   @Override
		   public void run(){
			   System.out.println("Hello,World");
			   
		   }
		   
		   };
		   
		   Thread thread = new Thread(runnable);
	        thread.start();
		   
		   
		   
		   
	   }

}
