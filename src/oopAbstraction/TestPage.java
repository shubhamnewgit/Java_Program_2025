package oopAbstraction;

public class TestPage {

	public static void main(String[] args) {
		
		LoginPage pg = new LoginPage();
		
		pg.login("shubham", "Shubham123");
		pg.url();
		pg.title();
		pg.footer();
		pg.pagetimeOut();
		LoginPage.displayPageLogo();
		Page.displayPageLogo();
	
		

	}

}
