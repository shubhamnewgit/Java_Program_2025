package oopEncapsulation;

public class Browser {
	
	public void launchBrowser() {
		System.out.println("Launching browser");
		
		cjeckBrowserVersion();
		checkOSCompatibility();
		checkRAMSpace();
		checkUpdateAvailable();
		System.out.println("browser has launched...");
		
	}
	
	private void cjeckBrowserVersion() {
		System.out.println("Checking browser version");
	}
	
	private void checkOSCompatibility() {
		System.out.println("checkOSCompatibility");
	}
	private void checkRAMSpace() {
		System.out.println("checkRAMSpace");
	}
	private void checkUpdateAvailable() {
		System.out.println("checkUpdateAvailable");
	}


}
