package jp.co.aforce.silentF;

public class Configuration {
	
	public static String appName;
	public static int version;
	
	 static {
	        appName = "あああ";
	        version = 1;
	    }

	
	public static void showInfo() {
		System.out.println("名前は"+appName+"、バージョンは"+version);
	}

}
