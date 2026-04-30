package jp.co.aforce.sample;

public class MyRunnable implements Runnable {
	public void run() {
		System.out.println("Hello from a thread!");
	}

	public static void main(String[] args) {

		MyRunnable runnable = new MyRunnable();

		Thread thread = new Thread(runnable);
		thread.start();
	}

}
