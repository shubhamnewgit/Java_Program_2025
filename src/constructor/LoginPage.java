package constructor;

public class LoginPage {
	
	String usereName;
	String passWord;
	
	public LoginPage(String userName, String passWord) {
		this.usereName = userName;
		this.passWord = passWord;
	}
	
	public void login() {
		System.out.println("Enter the username : " + usereName);
		System.out.println("Enter the password : " + passWord);
		System.out.println("Click on the login button");
		System.out.println("login id done...");
	}

	public static void main(String[] args) {
		
		LoginPage lp1 = new LoginPage("Shubham", "Shubham12345");
		lp1.login();
		
		LoginPage lp2 = new LoginPage("Snehal", "Snehal12345");
		lp2.login();
		
	}
}