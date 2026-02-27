package oopAbstraction;

public class LoginPage extends Page{
	
	public LoginPage() {
		System.out.println("login page constructor...");
	}

	
	public void login(String us, String pwd) {
		System.out.println("login with " + us + "and psw" + pwd);
	}
	
	@Override
	public void title() {
		System.out.println("Login page title..");
		
	}

	@Override
	public void url() {
		System.out.println("login page url...");
		
	}
	
	@Override
	public void pagetimeOut() {
		System.out.println("login page time out 10 sec");
	}

}
