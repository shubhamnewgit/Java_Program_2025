package superAndthisKeywords;

public class Page {
	
	public Page() {
		this("shubham");
		System.out.println("Page....default constructor");
	}
	
	
	public Page(String userName) {
		this("akash", "akash123");
		System.out.println("one para constructor.." + userName);
	}
	
	
	public Page(String userName, String pasw) {
		System.out.println("Two para constructor." + userName + " And " + pasw);
	}

}
