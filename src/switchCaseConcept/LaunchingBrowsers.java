package switchCaseConcept;

public class LaunchingBrowsers {

	public static void main(String[] args) {
		
		String browser = "chrome";

		switch (browser.trim().toLowerCase()) {
		case "chrome":
			System.out.println("launch chrome browser...");
			break;

		case "edge":
			System.out.println("launch edge browser...");
			break;

		case "firebox":
			System.out.println("launch firebox browser...");
			break;

		case "safari":
			System.out.println("launch safari browser...");
			break;

		default:
			System.out.println("Please pass correct browser..." + browser);
			break;
		}

	}

}
